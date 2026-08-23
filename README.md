# Creational Design Patterns

This Java project contains the two examples required in the assignment.

## Examples

- **Document Editor – Factory Pattern:** creates PDF, Word, or HTML documents based on the selected format.
- **Car Configuration – Builder Pattern:** builds a car step by step with required and optional features.

The `car-management-app` module is the bonus example. It creates a configured car and saves its information through the document factory.

## Run the project

1. Open the repository in IntelliJ IDEA.
2. Load it as a Maven project and select JDK 17.
3. Run `CarApp.java` from the `car-management-app` module.

To run the tests and check the required 85% coverage:

```bash
mvn clean verify
```

The coverage reports are generated in the `target/site/jacoco` folder of the Document Editor and Car Configurator modules.

## Reference

[Creational design patterns reference](https://github.com/DianaScurtu/design_patterns/tree/main/creational_design_patterns)
