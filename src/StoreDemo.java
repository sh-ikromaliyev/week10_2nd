public class StoreDemo {
    public static void main(String[] args) {

        Printable[] items = {
                new Product("Book", 20),
                new TaxableProduct("Phone", 500),
                new DigitalProduct("Game", 60, "download.com/game"),
                new Product("Pen", 2),
                new TaxableProduct("Laptop", 1000),
                new DigitalProduct("Software", 120, "download.com/software")
        };

        double totalTax = 0;

        for (Printable p : items) {
            p.print();

            if (p instanceof Taxable) {
                totalTax += ((Taxable) p).calculateTax();
            }
        }

        System.out.println("Total tax: $" + String.format("%.2f", totalTax));
    }
}