public class InsufficientFundsException extends Exception{
    private double a;

    public InsufficientFundsException(double a){
        this.a = a;
    }

    public String getMessage(){
        return "Insufficient funds  -- " + a;
    }
}
