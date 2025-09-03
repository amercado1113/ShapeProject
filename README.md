# ShapeProject (Java)

This project implements an abstract `Shape` class and three concrete shapes: `Sphere`, `Cylinder`, and `Cone`.
A simple driver `ShapeArray` creates one instance of each shape, stores them in an array, and prints their
surface area and volume using `toString()`.

## Files
- `Shape.java` — abstract class with `surface_area()` and `volume()`
- `Sphere.java` — radius; implements formulas
- `Cylinder.java` — radius & height; implements formulas
- `Cone.java` — radius & height; implements formulas (uses slant height for surface area)
- `ShapeArray.java` — driver with `main`
- `shape_uml.png` — simple UML diagram
- `.gitignore` — ignores `*.class`

## How to compile & run (macOS / Terminal)
```bash
cd ShapeProject
javac *.java
java ShapeArray
```

## Sample Output (values may vary with inputs)
```
Sphere (r=3.00) -> Surface Area: 113.10, Volume: 113.10
Cylinder (r=2.00, h=5.00) -> Surface Area: 87.96, Volume: 62.83
Cone (r=2.00, h=4.00) -> Surface Area: 40.67, Volume: 16.76
```

## Git (suggested)
```bash
git init
echo "*.class" > .gitignore
git add .
git commit -m "Initial commit: ShapeProject"
git branch -M main
git remote add origin https://github.com/<your-username>/ShapeProject.git
git push -u origin main
```
