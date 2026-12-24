<<<<<<< HEAD
# Vehicle Management System

## A. Project Overview
A console Java program that manages different types of vehicles and their drivers.

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`; `ElectricCar` extends `Car`.
- **Abstraction:** `Vehicle` is abstract and declares `startEngine()` and `stopEngine()` without implementations.
- **Association:** each `Vehicle` holds a reference to a `Driver`, and one `Driver` can serve several vehicles.

The assignment calls the Vehicle–Driver link both composition and aggregation. Because a driver is created outside the vehicle, can be shared and exists independently of it, the link is implemented as **aggregation**. In strict composition the vehicle would create and own its driver, which would prevent sharing.

## B. Class Hierarchy

    Vehicle (abstract)
    ├── Car
    │   └── ElectricCar
    ├── Motorcycle
    └── Truck

`Car`, `Motorcycle` and `Truck` inherit directly from `Vehicle`. `ElectricCar` inherits from `Vehicle` indirectly, through `Car`. Every constructor passes common data up the chain with `super(...)`.



### Overridden methods
| Method | Behavior in subclasses |
|---|---|
| `startEngine()` | Each class prints its own way of starting |
| `stopEngine()` | Each class prints its own way of stopping |
| `displayInfo()` | Calls `super.displayInfo()`, then adds class-specific fields |

### Access modifiers
| Modifier | Where | Why |
|---|---|---|
| `private` | `year`, `driver`, subclass fields, `Driver` fields | Encapsulation |
| `protected` | `brand`, `Vehicle` constructor | Needed by subclasses |
| default | `vehicleType()` | Internal helper, visible only in the same package |
| `public` | Behavior methods, concrete class constructors | The program's interface |

## C. Compile and Run
Requires JDK 8 or newer. From the project root:

    javac -d out src/*.java
    java -cp out Main

## D. Screenshots
![Program output](docs/screenshots/img.png)

Program output as text:

```
=== Vehicles ===
Toyota car: the engine starts with a push of the button.
Car: Toyota (2022)
  Doors: 4, fuel type: Petrol
Toyota car: the engine is switched off.

Ural motorcycle: kick-start, the engine roars.
Motorcycle: Ural (2019)
  Sidecar: yes
Ural motorcycle: the kill switch stops the engine.

Volvo truck: the diesel engine rumbles to life.
Truck: Volvo (2021)
  Capacity: 18.5 t, axles: 3
Volvo truck: the diesel engine shuts down.

Tesla electric car: the motor powers on silently.
ElectricCar: Tesla (2024)
  Doors: 4, fuel type: Electric
  Battery: 75 kWh
Tesla electric car: the motor powers off.

=== Drivers ===
Car Toyota -> Driver: Aigerim Sadykova, license: KZ-104582
Motorcycle Ural -> no driver assigned
Truck Volvo -> Driver: Daniyar Akhmetov, license: KZ-238917
ElectricCar Tesla -> Driver: Aigerim Sadykova, license: KZ-104582
```

## E. Reflection
Inheritance simplified the design because the shared data and behavior (brand, year, driver handling and basic information output) are written once in `Vehicle`. Each subclass only describes what makes it different, and adding `ElectricCar` required no changes to existing classes. Method overriding made it possible to store all vehicles in one `Vehicle[]` array and call the same methods in a loop, while Java chose the correct implementation for each object at runtime.

The main challenge with access modifiers was deciding how much to expose. A `protected` field is convenient for subclasses, but it is also visible to other classes in the same package, so it weakens encapsulation. For that reason only `brand` is `protected`, while `year` stays `private` and is available through a getter. Default access was also easy to misjudge: since all classes here are in the default package, `vehicleType()` is visible to every one of them, and its restriction would only matter if the project were split into packages.
=======
# oop-assignment-2
>>>>>>> 6b42d601d289a4285c8e6bbfac2a3f0e33edf214
