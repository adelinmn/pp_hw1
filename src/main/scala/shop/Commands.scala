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
        val cond: FilterCond = ("Barcode", (x: String) => x == barcode)
        val productOpt =
            queryT((Some(productsTable), "FILTER", cond))

        val rowOpt = productOpt.flatMap(_.data.headOption)

        rowOpt match {
            case Some(row) =>{
                val newRow = Map(
                    "name" -> row("Name"),
                    "quantity" -> quantity.toString,
                    "price" -> row("Price")
                )
                shopList.insert(newRow)
            }
            case None => shopList
        }
    }
    // 3.1.3
    def DELETE_PRODUCT(t: Table, name: String): Table = {
        val cond: FilterCond = ("name", (x: String) => x != name)
        queryT((Some(t), "FILTER", cond)).getOrElse(t)
    }
    // 3.1.4
    def EDIT_QUANTITY(t: Table, name: String, newQuantity: Int): Table = {
        val cond: FilterCond = ("name", (x: String) => x == name)
        queryT((Some(t), "UPDATE", cond, Map("quantity" -> newQuantity.toString)))
            .getOrElse(t)
    }
}
