# Assignment 2: Vehicle Management System

## A. Project overview

A console program in Java that keeps several kinds of vehicles and their drivers. It shows inheritance, abstraction and the link between two classes.

* Inheritance: `Car`, `Motorcycle` and `Truck` take `brand`, `year` and the common methods from `Vehicle`.
* Abstraction: `Vehicle` is abstract. It declares `startEngine()` and `stopEngine()`, and every subclass writes its own version.
* Composition and aggregation: every vehicle has a `Driver` field. The `Driver` object is created in `Main` and passed in, so one driver can belong to several vehicles. Strictly speaking this is aggregation.

## B. Class hierarchy

`Vehicle` is the abstract superclass. `Car`, `Motorcycle` and `Truck` extend it. `Driver` is a separate class that vehicles keep a link to.

* `Vehicle` has `brand`, `year` and `driver`.
* `Car` adds `doors` and `fuelType`.
* `Motorcycle` adds `hasSidecar`.
* `Truck` adds `capacity` and `numAxles`.

`Car`, `Motorcycle` and `Truck` override `startEngine()`, `stopEngine()` and `displayInfo()`. The first two print their own message. `displayInfo()` calls the `Vehicle` version with `super` and then prints the extra fields.

Access modifiers:

* `private`: fields are visible only inside their own class.
* `protected`: `getBrand()` in `Vehicle`, so subclasses can use the brand in messages.
* default (no modifier): `hasDriver()` in `Vehicle`, visible to classes in the same package.
* `public`: constructors and the methods that `Main` calls.

## C. How to compile and run

```
cd src
javac *.java
java Main
```

## D. Screenshots

![Program output](docs/screenshots/output.png)

## E. Reflection

Inheritance saved me from repeating code. Brand, year, the driver and the method that prints driver info are written once in `Vehicle`. Each subclass calls `super(brand, year)` and adds only its own fields. Overriding lets one loop over a `Vehicle[]` array work for all types, because Java picks the method of the real object.

The difficult part was choosing the access level. A `private` field in `Vehicle` cannot be read in `Car`, so I added a `protected` method `getBrand()` and left the field private. In Java `protected` also gives access to the whole package, and without a modifier a member is visible only in the package. I left `hasDriver()` without a modifier because only the classes in this program need it. All my classes are in one package, so the difference does not show up when the program runs.
