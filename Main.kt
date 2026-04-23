package builderFinal

fun main() {
    val purchaseOrderBuilder = PurchaseOrderBuilder()
    val procurementDirector = ProcurementDirector()
    procurementDirector.createStandardOfficeSupplyOrder(purchaseOrderBuilder)
    println(purchaseOrderBuilder)
    println(procurementDirector.createStandardOfficeSupplyOrder(purchaseOrderBuilder))

}
