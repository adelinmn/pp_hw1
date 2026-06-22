package database 

import scala.annotation.tailrec

type Row = Map[String, String]
type Tabular = List[Row]

object Table {
  // 2.1.1
  def apply(name: String, s: String): Table = {
    val lines = s.trim.split("\n").toList;
    val header = lines.head.split(",").toList;
    val data = lines.tail.map(line => header.zip(line.split(",").toList).toMap)
    Table(name, data)
  }
}

case class Table (tableName: String, tableData: Tabular) {

  def header: List[String] = tableData.head.keys.toList
  def data: Tabular = tableData
  def name: String = tableName

  // 2.1.2
  override def toString: String = {
    val headerString = this.header.mkString(",")
    val dataString = tableData
      .map(m => this.header.map(h => m(h))
      .mkString(",")).mkString("\n")
    headerString + "\n" + dataString
  }

  // 2.1.3
  def insert(row: Row): Table = {
    if(this.data.contains(row))
      Table(this.tableName, this.data)
    else
      Table(this.tableName, this.data :+ row)
  }

  // 2.1.4
  def delete(row: Row): Table = 
    Table(this.tableName, this.data.filter(_ != row))

  // 2.1.5
  def sort(column: String, ascending: Boolean = true): Table = {
    if (ascending)
      Table(this.tableName, this.data.sortBy(row => row(column)))
    else
      Table(this.tableName, this.data.sortBy(row => row(column))(using Ordering[String].reverse))
  }

  // 2.1.6
  def select(columns: List[String]): Table = 
    Table(this.tableName, this.data.map(row => row.filter((key, _) => columns.contains(key))))
}

extension (table: Table) {
  def apply(i: Int): Row = {
    table.data(i)
  }
}
