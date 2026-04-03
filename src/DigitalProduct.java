public class DigitalProduct extends TaxableProduct {
    private String downloadUrl;

    public DigitalProduct(String name, double price, String downloadUrl) {
        super(name, price);
        this.downloadUrl = downloadUrl;
    }

    public void print() {
        double tax = calculateTax();
        double total = price + tax;
        System.out.println(name +
                " | Price: $" + String.format("%.2f", price) +
                " | Tax: $" + String.format("%.2f", tax) +
                " | Total: $" + String.format("%.2f", total) +
                " | URL: " + downloadUrl);
    }
}