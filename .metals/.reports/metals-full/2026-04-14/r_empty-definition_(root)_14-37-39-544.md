error id: file://<WORKSPACE>/src/main/scala/database/Table.scala:
file://<WORKSPACE>/src/main/scala/database/Table.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -ordering.
	 -ordering#
	 -ordering().
	 -scala/Predef.ordering.
	 -scala/Predef.ordering#
	 -scala/Predef.ordering().
offset: 1261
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

  def header: List[String] = tableData.head.keys.toList
  def data: Tabular = tableData
  def name: String = tableName

  // 2.1.2
  override def toString: String = {
    val headerString = this.header.mkString("", ",", "\n")
    val dataString = tableData
      .map(m => this.header.map(h => m(h))
      .mkString(",")).mkString("\n")
    headerString + dataString
  }

  // 2.1.3
  def insert(row: Row): Table = {
    if(this.data.contains(row))
      Table(this.tableName, this.data)
    else
      Table(this.tableName, row::this.data)
  }

  // 2.1.4
  def delete(row: Row): Table = 
    Table(this.tableName, this.data.filter(_ != row))

  // 2.1.5
  def sort(column: String, ascending: Boolean = true): Table = {
    if (ascending)
      Table(this.tableName, this.data.sortBy(row => row(column))(using ordering@@))
    else
      Table(this.tableName, this.data.sortBy(row => row(column))(using ordering))
  }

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

empty definition using pc, found symbol in pc: 