public class Product implements Printable {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void print() {
        System.out.println(name + " | Price: $" + String.format("%.2f", price));
    }
}