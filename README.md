# Assignment 2: Vehicle Management System

## A. Project Overview

This is a simple Java program that works with vehicles and their drivers. It creates a car, a motorcycle and a truck, assigns drivers to them, stores them in an array and calls their methods in a loop.

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`.
- **Composition:** each `Vehicle` has a `Driver` object as a field.
- **Aggregation:** one `Driver` can be assigned to several vehicles. In `Main`, Ali drives both the car and the motorcycle.
- **Abstraction:** `Vehicle` is an abstract class. It says what every vehicle must do, and the subclasses decide how.

## B. Class Hierarchy

![UML diagram](docs/uml-diagram.png)

**Superclass and subclasses**

| Class | Type | Own fields |
|---|---|---|
| `Vehicle` | abstract superclass | `brand`, `year`, `driver` |
| `Car` | subclass of `Vehicle` | `doors`, `fuelType` |
| `Motorcycle` | subclass of `Vehicle` | `hasSidecar` |
| `Truck` | subclass of `Vehicle` | `capacity`, `numAxles` |

Each subclass constructor calls `super(brand, year)` to set the common fields.

**Overridden methods**

- `startEngine()` prints a start message with the details of the vehicle type.
- `stopEngine()` prints a stop message for the vehicle type.

`displayInfo()` is a concrete method in `Vehicle`. All subclasses inherit it.

**Access modifiers**

- `private`: fields of the subclasses and `Driver`, and the `driver` field in `Vehicle`. They are used only inside their own class.
- `protected`: `brand` and `year` in `Vehicle`, so subclasses can use them directly.
- default (no modifier): `startEngine()`, `stopEngine()`, `displayInfo()` and `displayDriverInfo()`. They are available inside the same package.
- `public`: classes, constructors, `setDriver()` and `getDriver()`.

## C. Instructions to Compile and Run

```
cd src
javac *.java
java Main
```

## D. Screenshots

![Program output](docs/screenshots/output.png)

## E. Reflection

Inheritance made the design simpler because `brand`, `year` and `displayInfo()` are written only once in `Vehicle`. The subclasses contain only their own fields and methods. Method overriding let each vehicle start and stop its engine in its own way. Because of this, one loop over a `Vehicle` array works for all vehicle types.

The main challenge was choosing between `protected` and default access. I made `brand` and `year` `protected` because the subclasses need them. In Java, `protected` members are also visible to the whole package, so they are less hidden than `private` ones. Default access works here because all classes are in one package, but these methods would not be available from another package.
