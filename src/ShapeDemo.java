public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle("Red", 3),
                new Rectangle("Blue", 4, 5),
                new Triangle("Green", 3, 4, 5),
                new Circle("Yellow", 2),
                new Rectangle("Black", 6, 7),
                new Triangle("White", 5, 5, 6)
        };

        double total = 0;

        for (Shape s : shapes) {
            s.displayInfo();
            total += s.getArea();
        }

        Shape largest = findLargest(shapes);
        System.out.println("Largest: " + largest.getClass().getSimpleName());

        System.out.println("Total area: " + total);
    }

    static Shape findLargest(Shape[] shapes) {
        Shape max = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > max.getArea()) {
                max = s;
            }
        }
        return max;
    }
}