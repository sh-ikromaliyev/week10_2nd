abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    abstract double getArea();
    abstract double getPerimeter();

    public void displayInfo() {
        System.out.println(
                getClass().getSimpleName() + " " +
                        color + " " +
                        getArea() + " " +
                        getPerimeter()
        );
    }
}