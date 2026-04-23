# Builder Pattern Example (Professional Scenario)

This folder contains a practical Builder Pattern example for a **purchase order** workflow.

## Files

- `PurchaseOrder.kt`: Product model (`PurchaseOrder` and `LineItem`).
- `PurchaseOrderBuilderInterface.kt`: Builder contract.
- `PurchaseOrderBuilder.kt`: Concrete builder with validation.
- `ProcurementDirector.kt`: Director that assembles a standard office supply order.
- `Runner.kt`: Tiny runnable demo.

## Why this example is practical

It represents a common business process where a purchase order has many fields and optional data. The Builder Pattern keeps object creation readable, controlled, and safe.

## Run only this example

Compile all Kotlin files and run the builderFinal demo entry point:

```zsh
cd "/Users/sebasmac/IdeaProjects/patternsDesign"
find src -name '*.kt' -print0 | xargs -0 kotlinc -d /tmp/patternsDesign.jar
kotlin -cp /tmp/patternsDesign.jar builderFinal.RunnerKt
```

