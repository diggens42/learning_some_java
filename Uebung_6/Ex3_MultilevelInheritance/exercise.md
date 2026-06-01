# Exercise 3: Multilevel Inheritance

## Topics
Multilevel inheritance (A → B → C), constructor chaining through multiple levels, method overriding at each level

## Background (from slides)
- In multilevel inheritance, a class inherits from another class, which itself is a derived class
- Each class serves as a base for the next class
- Example: A → B → C (C inherits B, B inherits A)
- Constructors chain: C calls B's constructor, B calls A's constructor

## Your Task

### 1. Create a class `Person`
- protected fields: `name` (String), `age` (int)
- Constructor `Person(String name, int age)`
- A method `getRole()` that returns `"Person"`
- A method `introduce()` that prints:
  ```
  Hi, I'm <name>, age <age>. Role: <getRole()>
  ```

### 2. Create a class `Employee` that extends Person
- Additional field: `employeeId` (String)
- Constructor `Employee(String name, int age, String employeeId)`
- `@Override getRole()` to return `"Employee"`
- A method `work()` that prints `"<name> is working. ID: <employeeId>"`

### 3. Create a class `Manager` that extends Employee
- Additional field: `department` (String)
- Constructor `Manager(String name, int age, String employeeId, String department)`
- `@Override getRole()` to return `"Manager of <department>"`
- A method `manage()` that prints `"<name> is managing the <department> department"`

### 4. In `main()`
- Create a `Person("Alice", 30)`
- Create an `Employee("Bob", 25, "E001")`
- Create a `Manager("Carol", 40, "E002", "Engineering")`
- Call `introduce()` on all three
- Call `work()` on the Employee and the Manager
- Call `manage()` on the Manager

## Expected Output
```
Hi, I'm Alice, age 30. Role: Person
Hi, I'm Bob, age 25. Role: Employee
Hi, I'm Carol, age 40. Role: Manager of Engineering
Bob is working. ID: E001
Carol is working. ID: E002
Carol is managing the Engineering department
```

## Think About
- How many `super()` calls happen when you create a Manager?
- Can a Manager call `introduce()`? Where is that method defined?
- Can an Employee call `manage()`? Why not?
- Notice how `getRole()` returns different things depending on which class the object actually is — this is **polymorphism**!
