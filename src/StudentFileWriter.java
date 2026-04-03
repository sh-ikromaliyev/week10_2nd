import java.io.*;
public class StudentFileWriter {
    public static void main(String[] args){
        File file = new File("students.txt");

        try (PrintWriter out = new PrintWriter(file)){
            out.println("A B 2.3 D");
            out.println("A B 3 D");
            out.println("A B 3 D");
        }
        catch (IOException e) {
            System.out.println("Error!");
        }
    }
}
