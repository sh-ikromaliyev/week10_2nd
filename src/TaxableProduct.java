public class TaxableProduct extends Product implements Taxable {

    public TaxableProduct(String name, double price) {
        super(name, price);
    }

    public double calculateTax() {
        return price * TAX_RATE;
    }

    public void print() {
        double tax = calculateTax();
        double total = price + tax;
        System.out.println(name +
                " | Price: $" + String.format("%.2f", price) +
                " | Tax: $" + String.format("%.2f", tax) +
                " | Total: $" + String.format("%.2f", total));
    }
}