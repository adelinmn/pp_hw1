error id: file://<WORKSPACE>/src/main/scala/shop/Commands.scala:scala/Any#toString().
file://<WORKSPACE>/src/main/scala/shop/Commands.scala
empty definition using pc, found symbol in pc: scala/Any#toString().
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -quantity/toString.
	 -quantity/toString#
	 -quantity/toString().
	 -scala/Predef.quantity.toString.
	 -scala/Predef.quantity.toString#
	 -scala/Predef.quantity.toString().
offset: 775
uri: file://<WORKSPACE>/src/main/scala/shop/Commands.scala
text:
```scala
package shop
import database.Table
import database.queryT
import database.Field
import database.Not
import database.PP_SQL_Table_Filter
import database.PP_SQL_Table_Update
import database.FilterCond
import database.tuple2Field
class Commands(productsTable: Table) {
    // 3.1.1
    def START_SHOPPING() : Table = Table("Shopping cart", "")
    // 3.1.2
    def ADD_PRODUCT(shopList: Table, barcode: String, quantity: Int): Table = {
        val productOpt =
            queryT((Some(productsTable), "FILTER", ("Barcode", (x: String) => x == barcode)))

        val rowOpt = productOpt.flatMap(_.data.headOption)

        rowOpt match {
            case Some(row) =>
            val newRow = Map(
                "Name" -> row("Name"),
                "Quantity" -> quantity.@@toString,
                "Price" -> row("Price")
            )
            shopList.insert(newRow)

            case None =>
            shopList
        }
    }
    // 3.1.3
    def DELETE_PRODUCT(t: Table, name: String): Table = {

    }
    // 3.1.4
    def EDIT_QUANTITY(t: Table, name: String, newQuantity: Int): Table = {

    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: scala/Any#toString().