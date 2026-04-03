public class ShapeDemo {

    public static Shape findLargest(Shape[] shapes) {
        Shape largest = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > largest.getArea()) {
                largest = s;
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle("Red", 5),
                new Circle("Blue", 3),
                new Rectangle("Green", 4, 6),
                new Rectangle("Yellow", 7, 2),
                new Triangle(3, 4, 5, "Purple"),
                new Triangle(6, 8, 10, "Orange")
        };

        for (Shape s : shapes) {
            s.displayInfo();
        }

        Shape largest = findLargest(shapes);
        System.out.println("\nLargest shape: ");
        largest.displayInfo();

        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.getArea();
        }
        System.out.println("\nTotal combined area: " + totalArea);
    }
}