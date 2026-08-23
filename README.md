# Creational Design Patterns Assignment

This repository contains the two required exercises and the bonus implementation.

## 1. Document Editor — Factory Pattern

- Supports PDF, Word, and HTML documents.
- Uses a common `Document` interface.
- `DocumentFactory` creates the selected document type.
- `DocumentEditor` works without depending on concrete document classes.

## 2. Car Configuration — Builder Pattern

- Builds a car step by step using `CarBuilder`.
- Supports engine, transmission, interior, exterior, and safety options.
- Optional features can be added without using a large constructor.

## Bonus

- Unit tests are included for both exercises.
- JaCoCo checks that line coverage is at least 85%.
- Car Configurator coverage: 100%.
- Document Editor coverage: 96.9%.
- The `car-management-app` module combines both exercises in one application.
