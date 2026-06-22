error id: file://<WORKSPACE>/src/main/scala/database/Table.scala:key.
file://<WORKSPACE>/src/main/scala/database/Table.scala
empty definition using pc, found symbol in pc: key.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -tablseData/head/key.
	 -scala/Predef.tablseData.head.key.
offset: 672
uri: file://<WORKSPACE>/src/main/scala/database/Table.scala
text:
```scala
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

  def header: List[String] = tableData.headOption.map(_.keys.toList).getOrElse(Nil)
  def data: Tabular = tableData
  def name: String = tableName

  // 2.1.2
  override def toString: String = {
    val header = tableData.head.key@@s.mkString("", ",", "\n")
    val data = tableData.map(m => header.map(h => m(h)).mkString(",")).mkString("\n")
    header + data
  }

  // 2.1.3
  def insert(row: Row): Table = {

  }

  // 2.1.4
  def delete(row: Row): Table = ???

  // 2.1.5
  def sort(column: String, ascending: Boolean = true): Table = ???

  // 2.1.6
  def select(columns: List[String]): Table = ???
}

extension (table: Table) {
  def apply(i: Int): Row = {
    table.data(i)
  }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: key.