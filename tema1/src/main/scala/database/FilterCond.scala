package database 

import scala.language.implicitConversions
import java.util.function.Predicate
import java.nio.file.DirectoryStream.Filter

// 2.2.1
trait FilterCond {def eval(r: Row): Option[Boolean]}

case class Field(colName: String, predicate: String => Boolean) extends FilterCond {
  override def eval(r: Row): Option[Boolean] = r.get(colName) match
    case None => None
    case Some(col) => Some(predicate(col))
}

case class Compound(op: (Boolean, Boolean) => Boolean, conditions: List[FilterCond]) extends FilterCond {
  override def eval(r: Row): Option[Boolean] = 
    if(conditions.isEmpty)
      Some(true)
    else{
      conditions.tail.foldLeft(conditions.head.eval(r))((acc, cond) => {
        val ev = cond.eval(r);
        (acc, ev) match
          case (Some(acc), Some(ev)) => Some(op(acc, ev))
          case _ => None
        }
      )
    }
}

case class Not(f: FilterCond) extends FilterCond {
  override def eval(r: Row): Option[Boolean] = {
    val ev = f.eval(r);
    ev match
      case Some(value) => Some(!value)
      case None => None    
  }
}

def And(f1: FilterCond, f2: FilterCond): FilterCond = Compound(_&&_, List(f1, f2))
def Or(f1: FilterCond, f2: FilterCond): FilterCond = Compound(_||_, List(f1, f2))
def Equal(f1: FilterCond, f2: FilterCond): FilterCond = Compound(_==_, List(f1, f2))

case class Any(fs: List[FilterCond]) extends FilterCond {
  override def eval(r: Row): Option[Boolean] = Compound(_||_, fs).eval(r)
}

case class All(fs: List[FilterCond]) extends FilterCond {
  override def eval(r: Row): Option[Boolean] = Compound(_&&_, fs).eval(r)
}

// 2.2.2
extension (f: FilterCond) {
  def ===(other: FilterCond): FilterCond = Equal(f, other)
  def &&(other: FilterCond): FilterCond = And(f, other)
  def ||(other: FilterCond): FilterCond = Or(f, other)
  def unary_! : FilterCond = Not(f)
}

// 2.2.3
implicit def tuple2Field(t: (String, String => Boolean)): Field = Field(t._1, t._2)

extension(t: Table) {
    // 2.2.4
    def filter(f: FilterCond): Table = 
      Table(t.tableName, t.data.filter(row => f.eval(row).getOrElse(false)))

    // 2.2.5
    def update(f: FilterCond, updates: Map[String, String]): Table = 
      Table(
        t.tableName,
        t.data.map{row => 
          if(f.eval(row).contains(true))
            row.map{ case (key, value) => key -> updates.getOrElse(key, value)}
          else
            row
        }
      )
}