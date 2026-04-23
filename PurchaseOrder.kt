package builderFinal

data class PurchaseOrder(
    val supplierName: String,
    val requestedBy: String,
    val department: String,
    val currency: String,
    val paymentTermsDays: Int,
    val deliveryDate: String,
    val approved: Boolean,
    val notes: String?
)



