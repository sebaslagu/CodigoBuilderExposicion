package builderFinal

class ProcurementDirector {

    fun createStandardOfficeSupplyOrder(builder: PurchaseOrderBuilder): PurchaseOrder {
        /*
        builder.setSupplierName("Global Office Supplies Inc.")
        builder.setRequestedBy("Finance Team")
        builder.setDepartment("Operations")
        builder.setCurrency("USD")
        builder.addLineItem("Laptop Docking Station", 5, 179.99)
        builder.addLineItem("Ergonomic Keyboard", 10, 69.50)
        builder.setPaymentTermsDays(45)
        builder.setDeliveryDate("2026-05-05")
        builder.setApproved(true)
        builder.setNotes("Priority order for Q2 onboarding")
        builder.build()
         */
        return builder
            .setSupplierName("Global Office Supplies Inc.")
            .setRequestedBy("Finance Team")
            .setDepartment("Operations")
            .setCurrency("USD")
            .setPaymentTermsDays(45)
            .setDeliveryDate("2026-05-05")
            .setApproved(true)
            .setNotes("Priority order for Q2 onboarding")
            .build()
    }

}



