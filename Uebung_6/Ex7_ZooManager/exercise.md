# Exercise 7: Zoo Manager — Putting It All Together

## Topics
Abstract classes, multilevel + hierarchical inheritance, polymorphism, arrays of base type, Scanner, `instanceof`

This is the final exercise. It requires you to **DESIGN** a class hierarchy, not just fill in blanks. Think before you code!

## Class Hierarchy
```
            Animal (abstract)
            /            \
       Mammal            Bird
       /    \            /    \
    Lion  Elephant   Eagle  Penguin
```

## Your Task

### 1. Create ABSTRACT class `Animal`
- protected fields: `name` (String), `age` (int)
- Constructor `Animal(String name, int age)`
- ABSTRACT method: `String makeSound()` — returns the sound (e.g. "Roar!")
- ABSTRACT method: `String diet()` — returns what it eats (e.g. "meat")
- Concrete method: `void showInfo()` — prints: `"<name> (age <age>) — <makeSound()> — eats <diet()>"`
- `@Override toString()` → `"<ClassName>: <name>"`

### 2. Create ABSTRACT class `Mammal` extends Animal
- Additional field: `furColor` (String)
- Constructor that chains to super
- Concrete method: `String getType()` → returns `"Mammal"`

### 3. Create ABSTRACT class `Bird` extends Animal
- Additional field: `canFly` (boolean)
- Constructor that chains to super
- Concrete method: `String getType()` → returns `"Bird"`
- Concrete method: `void tryToFly()` → prints `"<name> is flying!"` or `"<name> cannot fly."`

### 4. Create concrete classes
- **Lion** extends Mammal: `makeSound` → "Roar!", `diet` → "meat"
- **Elephant** extends Mammal: `makeSound` → "Trumpet!", `diet` → "plants"
- **Eagle** extends Bird: `makeSound` → "Screech!", `diet` → "fish"
- **Penguin** extends Bird: `makeSound` → "Honk!", `diet` → "fish"
  *(Hint: Penguin cannot fly, Eagle can)*

### 5. In `main()`, build an interactive zoo
- Use an `Animal` array of size 10 (zoo capacity)
- Track how many animals are in the zoo with a counter
- Scanner menu:
  ```
  [1] Add animal (ask type: lion/elephant/eagle/penguin, then name, age)
  [2] List all animals (call showInfo on each)
  [3] Make all animals speak (call makeSound on each)
  [4] Show only birds (use instanceof to filter)
  [5] Show only mammals (use instanceof to filter)
  [6] Make birds fly (call tryToFly on each Bird)
  [7] Quit
  ```

## Example Session
```
=== ZOO MANAGER ===
[1] Add  [2] List  [3] Speak  [4] Birds  [5] Mammals  [6] Fly  [7] Quit
Choice: 1
Type (lion/elephant/eagle/penguin): lion
Name: Simba
Age: 5
Added Lion: Simba to the zoo!
Choice: 1
Type: penguin
Name: Pingu
Age: 3
Added Penguin: Pingu to the zoo!
Choice: 2
Simba (age 5) — Roar! — eats meat
Pingu (age 3) — Honk! — eats fish
Choice: 6
Pingu cannot fly.
Choice: 7
Zoo closed. Goodbye!
```

## Hints
- `Animal[] zoo = new Animal[10];` — stores ANY animal type!
- `int count = 0;` — tracks how many animals added
- `zoo[count] = new Lion("Simba", 5, "golden"); count++;`
- To filter: `if (zoo[i] instanceof Bird) { Bird b = (Bird) zoo[i]; ... }`
- For adding animals, use a switch or if-else on the type string
- Don't forget: `sc.nextLine()` after `sc.nextInt()` to consume newline

## Think About
- Why can we store a Lion in an `Animal[]` array?
- Why do we need `instanceof` to call `tryToFly()`? (Animal doesn't have `tryToFly` — only Bird does!)
- This is 3 levels deep: Animal → Mammal → Lion. How many constructors get called when you create a Lion?
- Could you add a new animal type (e.g. Fish) without changing the existing code much? That's the power of good OOP design!
