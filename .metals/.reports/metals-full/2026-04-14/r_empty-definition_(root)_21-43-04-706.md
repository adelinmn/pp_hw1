error id: file://<WORKSPACE>/src/main/scala/shop/Commands.scala:
file://<WORKSPACE>/src/main/scala/shop/Commands.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -barcode.
	 -barcode#
	 -barcode().
	 -scala/Predef.barcode.
	 -scala/Predef.barcode#
	 -scala/Predef.barcode().
offset: 467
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
class Commands(productsTable: Table) {
    // 3.1.1
    def START_SHOPPING() : Table = Table("Shopping cart", "")
    // 3.1.2
    def ADD_PRODUCT(shopList: Table, barcode: String, quantity: Int): Table = {
        val productOpt = queryT((Some(productsTable), "FILTER", ("barcode", _ == barcode@@)))
        val rowOpt = productOpt.flatMap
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

empty definition using pc, found symbol in pc: 