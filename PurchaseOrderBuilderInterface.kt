package builderFinal

interface PurchaseOrderBuilderInterface {
    fun setSupplierName(supplierName: String): PurchaseOrderBuilderInterface
    fun setRequestedBy(requestedBy: String): PurchaseOrderBuilderInterface
    fun setDepartment(department: String): PurchaseOrderBuilderInterface
    fun setCurrency(currency: String): PurchaseOrderBuilderInterface
    fun setPaymentTermsDays(paymentTermsDays: Int): PurchaseOrderBuilderInterface
    fun setDeliveryDate(deliveryDate: String): PurchaseOrderBuilderInterface
    fun setApproved(approved: Boolean): PurchaseOrderBuilderInterface
    fun setNotes(notes: String): PurchaseOrderBuilderInterface
    fun build(): PurchaseOrder
}

