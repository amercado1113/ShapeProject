public class Cone extends Shape {
    private double radius;
    private double height;

    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    private double slantHeight() {
        return Math.sqrt(radius * radius + height * height);
    }

    @Override
    public double surface_area() {
        double s = slantHeight();
        return Math.PI * radius * (radius + s);
    }

    @Override
    public double volume() {
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return String.format("Cone (r=%.2f, h=%.2f) -> Surface Area: %.2f, Volume: %.2f",
                radius, height, surface_area(), volume());
    }
}
