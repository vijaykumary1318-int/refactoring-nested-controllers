# Refactoring Nested Controllers

A nested-conditional backend router refactored into a modular class-based Java system.

| File | Role |
|---|---|
| BloatedRouter.java | Original nested if-else version (before) |
| Router.java | Looks up the handler for a method and path |
| Controller.java | Interface every controller implements |
| UserController.java, OrderController.java | Routes for each resource |
| Guards.java | Reusable login, admin and body checks |
| Request.java | Request data |
| Main.java | Demo and before/after comparison |

## Run (Java 17+)
    javac *.java
    java Main
