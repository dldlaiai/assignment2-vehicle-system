# Assignment 2: Vehicle Management System (OOP - Inheritance and Abstraction)
Made by Dalida Ibrayeva, ST-2607
## Project Overview
The **Vehicle Management System** is a Java console application designed to model and manage a fleet of different transport types and their assigned drivers. The project demonstrates core Object-Oriented Programming (OOP) principles:
- **Abstraction:** Defined through the abstract `Vehicle` class, establishing a common contract (`startEngine()`, `stopEngine()`) while hiding implementation details.
- **Inheritance:** Implemented by extending the `Vehicle` superclass into specialized subclasses (`Car`, `Motorcycle`, `Truck`) using constructor chaining (`super`).
- **Composition & Aggregation:** Modeled via the relationship between `Vehicle` and `Driver`, where each vehicle holds a `Driver` object (composition), and a single `Driver` instance can be shared across multiple vehicles (aggregation).

---

## Class Hierarchy

### 1. Superclass and Subclasses
- **`Vehicle` (Abstract Superclass):** Holds shared attributes (`brand`, `year`, `driver`), defines abstract lifecycle methods (`startEngine()`, `stopEngine()`), and provides concrete methods (`displayInfo()`, `displayDriver()`).
- **`Car` (Subclass of `Vehicle`):** Adds `doors` and `fuelType` attributes and implements car-specific engine behavior.
- **`Motorcycle` (Subclass of `Vehicle`):** Adds the `hasSidecar` boolean flag and implements motorcycle-specific engine behavior.
- **`Truck` (Subclass of `Vehicle`):** Adds `capacity` (in tons) and `numAxles` and implements heavy truck engine behavior.
- **`Driver` (Associated Class):** Stores `name` and `licenseNumber` and prints driver details.

### 2. Overridden Methods
Each subclass overrides two abstract methods from `Vehicle`:
- `startEngine()`: Outputs a customized startup message reflecting the vehicle type and its specific attributes (e.g., fuel type, sidecar presence, or cargo capacity).
- `stopEngine()`: Outputs a customized shutdown message tailored to each vehicle type.

### 3. Access Modifiers Used
- **`private`:** Used in `Driver` (`name`, `licenseNumber`) and subclasses (`doors`, `hasSidecar`, `capacity`) to enforce strict encapsulation.
- **`protected`:** Used in `Vehicle` (`brand`, `year`, `driver`) so subclasses can directly access inherited fields without exposing them globally.
- **`default` (package-private):** Used for `fuelType` in `Car` and `numAxles` in `Truck` to allow direct access within the same package while restricting external packages.
- **`public`:** Used for constructors, overridden methods, and getters/setters to provide a clean interface for `Main`.

---

## Instructions to Compile and Run

Open a terminal in the root directory of the repository (`assignment2-vehicle-system/`) and run:

```bash
cd src
javac *.java
java Main
```

---

## Screenshots

Below is the console output demonstrating polymorphic method calls across the `Vehicle` array and `Driver` associations:

![Program Output](docs/screenshots/output.png)

---

## Reflection Section

Using inheritance significantly simplified the system design by eliminating duplicate code across `Car`, `Motorcycle`, and `Truck`. Instead of rewriting `brand`, `year`, `driver` management, and `displayInfo()` three times, all shared state and logic were centralized in the abstract `Vehicle` class. Furthermore, storing all subclass instances inside a single `Vehicle[]` array allowed `Main` to process heterogeneous objects uniformly through polymorphism.

Method overriding made it possible to customize behavior while preserving a consistent interface: calling `startEngine()` and `stopEngine()` inside a single loop dynamically triggered the exact implementation for each vehicle type. While working with `protected` and `default` access modifiers, the main challenge was balancing accessibility and encapsulation—ensuring subclasses could read inherited fields directly without accidentally exposing internal state to unrelated classes or breaking package boundaries if classes are later moved into subpackages.
