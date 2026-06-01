# Exercise 5: Abstract Classes — Abstract Shapes (LC-02 from slides)

## Topics
`abstract` classes, `abstract` methods, `@Override`, `toString()`, `equals()` — from slides 20-22

## Background (from slides)
- Sometimes we don't want the base class to be instantiated
- We declare it as `abstract` — it **MUST** be derived
- Abstract classes can have:
  - Fields
  - Methods WITH bodies (concrete methods)
  - Abstract methods (only signature, NO body)
  - Constructors
  - `main()` method
- You **CANNOT** do: `new AbstractClass()` — compiler error!
- But you **CAN** have a reference: `Shape s = new Circle(5);`

## Your Task (based on LC-02, slide 22)

### 1. Create an ABSTRACT class `Shape`
- An ABSTRACT method: `void draw()`
  *(no body! just: `abstract void draw();`)*
- Note: abstract methods force ALL child classes to implement them

### 2. Create `Rectangle` extends Shape
- Fields: `width` (int), `height` (int)
- Constructor, `draw()` implementation
- `@Override toString()` to return `"Rectangle(width x height)"`
- `@Override equals(Object obj)` to return true if same width & height

### 3. Create `Square` extends Rectangle
- Constructor `Square(int size)` — calls `super(size, size)`
- `@Override toString()` to return `"Square(size x size)"`
- `@Override equals()` — two squares are equal if same size

### 4. Create `Circle` extends Shape
- Field: `diameter` (int)
- Constructor, `draw()`, `toString()`, `equals()`

### 5. In `main()`
- Create: `rect1 = Rectangle(4, 3)`, `rect2 = Rectangle(4, 3)`, `square = Square(5)`, `circle = Circle(6)`
- Print whether rect1 equals rect2 (should be true)
- Print whether rect1 equals square (should be false)
- Put all four shapes in an array: `Shape[] shapes = {...}`
- Loop through and print only UNIQUE shapes (skip a shape if it equals one you already printed)

### BONUS
Try this line and explain why it fails:
```java
Shape s = new Shape();
```

## Expected Output
```
rect1.equals(rect2)? true
rect1.equals(square)? false
Unique shapes:
Rectangle(4 x 3)
Square(5 x 5)
Circle(diameter 6)
```

## Hint for `equals()`
```java
@Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof Rectangle)) return false;
    Rectangle other = (Rectangle) obj;
    return this.width == other.width && this.height == other.height;
}
```

## Think About
- What error do you get if Rectangle doesn't implement `draw()`?
- Can you store a Rectangle in a Shape variable? Why?
- Why does the slide say "we cannot instantiate an abstract class, but we can have references to it"?
