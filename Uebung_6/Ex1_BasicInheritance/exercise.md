# Exercise 1: Basic Inheritance — First Steps with `extends`

## Topics
`extends`, inheriting fields and methods, parent/child classes

## Background (from slides)
- Inheritance lets a class inherit features (fields, methods) from another class
- The parent class is also called: super class, base class
- The child class is also called: sub class, derived class, extended class
- In Java, we use the keyword `extends` to inherit

## Your Task

### 1. Create a class `Vehicle`
- A field `brand` (String)
- A field `maxSpeed` (int)
- A constructor that takes both values
- A method `describe()` that prints:
  ```
  Vehicle: <brand>, Max Speed: <maxSpeed> km/h
  ```

### 2. Create a class `Car` that extends Vehicle
- An additional field `numDoors` (int)
- A constructor that takes brand, maxSpeed, and numDoors
  *(Hint: you'll need to call the parent constructor somehow!)*
- Override the `describe()` method to also print the number of doors

### 3. Create a class `Motorcycle` that extends Vehicle
- An additional field `hasSidecar` (boolean)
- A constructor and an overridden `describe()` method

### 4. In `main()`, create:
- A Vehicle with brand "Generic", maxSpeed 100
- A Car with brand "BMW", maxSpeed 250, 4 doors
- A Motorcycle with brand "Harley", maxSpeed 180, no sidecar
- Call `describe()` on all three

## Expected Output
```
Vehicle: Generic, Max Speed: 100 km/h
Car: BMW, Max Speed: 250 km/h, Doors: 4
Motorcycle: Harley, Max Speed: 180 km/h, Sidecar: no
```

## Hints
- If you get a compilation error about constructors, think about what the child class constructor needs to do **FIRST**
- You already know this from C++: child constructors must initialize the parent part of the object
