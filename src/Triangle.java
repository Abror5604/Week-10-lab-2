public class Triangle extends Shape {
    double side1, side2, side3;

    public Triangle(double side1, double side2, double side3, String color) {
        super(color);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }
    @Override
    public double getArea() {
        double S=(side1+side2+side3)/2;
        return Math.sqrt(S*(S-side1)*(S-side2)*(S-side3));
    }
}
