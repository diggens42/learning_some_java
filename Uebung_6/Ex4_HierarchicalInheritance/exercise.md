# Exercise 4: Hierarchical Inheritance — Shapes (LC-01 from slides)

## Topics
Hierarchical inheritance, `@Override`, the Shapes exercise from your professor's slides (slide 15)

## Background (from slides)
- Hierarchical inheritance: one parent, multiple children
- Example: Shape → Circle, Rectangle; Rectangle → Square
- **This is your professor's LC-01 exercise — likely exam material!**

## Your Task (directly from slide 15)

### 1. Create a class `Shape`
- A method `draw()` that prints `"Drawing a shape"`

### 2. Create a class `Rectangle` that extends Shape
- Fields: `width` (int), `height` (int)
- Constructor `Rectangle(int width, int height)`
- `@Override draw()` to print:
  ```
  Drawing Rectangle: <width> x <height>
  ```
  Then draw it with `*` characters, e.g. for 4x3:
  ```
  * * * *
  * * * *
  * * * *
  ```

### 3. Create a class `Square` that extends Rectangle
- Constructor `Square(int size)` — calls `super(size, size)`
- `@Override draw()` to print:
  ```
  Drawing Square: <size> x <size>
  ```
  Then draw it with `*` characters

### 4. Create a class `Circle` that extends Shape
- Field: `diameter` (int)
- Constructor `Circle(int diameter)`
- `@Override draw()` to print:
  ```
  Drawing Circle: diameter <diameter>
  ```
  Then draw a rough circle using `*` characters
  *(Hint: for each row, check if the point is inside the circle using distance from center)*

### 5. In `main()`, create and draw:
- A Circle with diameter 6
- A Rectangle with size 4 x 3
- A Square with size 5 x 5

## Expected Output (approximate — circle may vary)
```
Drawing Circle: diameter 6
    * *
  * * * *
* * * * * *
* * * * * *
  * * * *
    * *
Drawing Rectangle: 4 x 3
* * * *
* * * *
* * * *
Drawing Square: 5 x 5
* * * * *
* * * * *
* * * * *
* * * * *
* * * * *
```

## Hints
- Square IS-A Rectangle (with equal width and height)
- For the circle: use the equation `(x-cx)^2 + (y-cy)^2 <= r^2` where cx,cy is the center and r is the radius
- Don't stress about a perfect circle — a rough approximation is fine
- If the circle is too hard, just print "O" repeated diameter times as a placeholder and come back to it later
