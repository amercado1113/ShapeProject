public class ShapeArray {
    public static void main(String[] args) {
        Shape sphere = new Sphere(3.0);
        Shape cylinder = new Cylinder(2.0, 5.0);
        Shape cone = new Cone(2.0, 4.0);

        Shape[] shapeArray = { sphere, cylinder, cone };

        for (Shape s : shapeArray) {
            System.out.println(s.toString());
        }
    }
}
