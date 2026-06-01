# Exercise 2: `super`, `protected`, and `@Override`

## Topics
`super` keyword, `protected` access modifier, `@Override`, calling parent constructors, accessing parent methods

## Background (from slides)
- `super` accesses members of the super class
- `super()` calls the parent constructor — **MUST be the first statement**
- `protected` makes members visible to child classes (and same package)
- `@Override` marks methods that override a parent's method
- You **CANNOT** access private members of a super class (even with `super`)

## Your Task

### 1. Create a class `Animal`
- A **PROTECTED** field `name` (String)
- A **PRIVATE** field `age` (int)
- A constructor `Animal(String name, int age)`
- A method `makeSound()` that prints `"<name> makes a sound"`
- A method `getInfo()` that prints `"<name>, age <age>"`
- A getter for age (since age is private, children need this!)

### 2. Create a class `Dog` that extends Animal
- An additional field `breed` (String)
- Constructor `Dog(String name, int age, String breed)` that calls `super(name, age)`
- `@Override makeSound()` to print `"<name> says: Woof!"`
  *(Hint: name is protected, so you can access it directly!)*
- `@Override getInfo()` to **FIRST** call `super.getInfo()`, **THEN** print `"Breed: <breed>"`

### 3. Create a class `Cat` that extends Animal
- An additional field `isIndoor` (boolean)
- Constructor, `@Override makeSound()` ("Meow!"), and `@Override getInfo()` (show indoor/outdoor status)

### 4. In `main()`
- Create a `Dog("Rex", 5, "German Shepherd")`
- Create a `Cat("Whiskers", 3, true)`
- Call `makeSound()` and `getInfo()` on both

## Expected Output
```
Rex says: Woof!
Rex, age 5
Breed: German Shepherd
---
Whiskers says: Meow!
Whiskers, age 3
Indoor cat
```

## Think About
- Why is `name` protected but `age` is private?
- What happens if you try to access `age` directly in Dog?
- What happens if you forget `super()` in the Dog constructor?
- Try removing `@Override` — does it still work? Why use it then?
