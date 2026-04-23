package builderFinal

class PurchaseOrderBuilder : PurchaseOrderBuilderInterface {

    private var supplierName: String? = null
    private var requestedBy: String? = null
    private var department: String? = null
    private var currency: String = "USD"
    private var paymentTermsDays: Int = 30
    private var deliveryDate: String = "TBD"
    private var approved: Boolean = false
    private var notes: String? = null

    override fun setSupplierName(supplierName: String): PurchaseOrderBuilderInterface {
        this.supplierName = supplierName
        return this
    }

    override fun setRequestedBy(requestedBy: String): PurchaseOrderBuilderInterface {
        this.requestedBy = requestedBy
        return this
    }

    override fun setDepartment(department: String): PurchaseOrderBuilderInterface {
        this.department = department
        return this
    }

    override fun setCurrency(currency: String): PurchaseOrderBuilderInterface {
        this.currency = currency
        return this
    }



    override fun setPaymentTermsDays(paymentTermsDays: Int): PurchaseOrderBuilderInterface {
        require(paymentTermsDays > 0) { "Payment terms must be greater than 0" }
        this.paymentTermsDays = paymentTermsDays
        return this
    }

    override fun setDeliveryDate(deliveryDate: String): PurchaseOrderBuilderInterface {
        this.deliveryDate = deliveryDate
        return this
    }

    override fun setApproved(approved: Boolean): PurchaseOrderBuilderInterface {
        this.approved = approved
        return this
    }

    override fun setNotes(notes: String): PurchaseOrderBuilderInterface {
        this.notes = notes
        return this
    }

    override fun build(): PurchaseOrder {
        val finalSupplierName = requireNotNull(supplierName) { "Supplier name is required" }
        val finalRequestedBy = requireNotNull(requestedBy) { "Requested by is required" }
        val finalDepartment = requireNotNull(department) { "Department is required" }


        return PurchaseOrder(
            supplierName = finalSupplierName,
            requestedBy = finalRequestedBy,
            department = finalDepartment,
            currency = currency,
            paymentTermsDays = paymentTermsDays,
            deliveryDate = deliveryDate,
            approved = approved,
            notes = notes
        )
    }

    override fun toString(): String {
        return "PurchaseOrderBuilder(supplierName=$supplierName, requestedBy=$requestedBy, department=$department, currency=$currency, paymentTermsDays=$paymentTermsDays, deliveryDate=$deliveryDate, approved=$approved, notes=$notes)"
    }
}

