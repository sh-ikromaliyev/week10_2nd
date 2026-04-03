public class BankApp {
    public static void main(String[] args){
        BankAccount acc = new BankAccount(1000.0);
        System.out.println(acc.getBalance());
        try{
            acc.withdraw(2000);

        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}
