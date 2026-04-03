import java.util.InputMismatchException;
import java.util.Scanner;

class SafeCalculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while (true){
            try{
                System.out.print("1st number: ");
                String input1 = sc.nextLine();
                if(input1.equals("exit")){
                    break;
                }
                System.out.print("2nd number: ");
                String input2 = sc.nextLine();
                if(input2.equals("exit")){
                    break;
                }
                int a = Integer.parseInt(input1);
                int b = Integer.parseInt(input2);
                int result = a/b;
                System.out.println(a/b);
            } catch (NumberFormatException e){
                System.out.println("Wrong format!");
            }
            catch (ArithmeticException e){
                System.out.println("Dividing by 0");
            }
            finally {
                System.out.println("----------");
            }
        }
    }
}