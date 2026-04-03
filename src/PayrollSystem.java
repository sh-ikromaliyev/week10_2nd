public class PayrollSystem {
    public static void main(String[] args) {

        Employee[] employees = {
                new FullTimeEmployee("Ali", "E01", 12000),
                new PartTimeEmployee("John", "E02", 10, 80),
                new CommissionEmployee("Sara", "E03", 500, 2000, 0.1),
                new FullTimeEmployee("Mike", "E04", -5000),
                new PartTimeEmployee("Emma", "E05", 15, -10)
        };

        double total = 0;

        for (Employee e : employees) {
            total += e.printPaySlip();
        }

        System.out.println("Total payroll: $" + String.format("%.2f", total));
    }
}