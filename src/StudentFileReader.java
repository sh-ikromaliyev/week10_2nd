import java.io.*;
import java.util.Scanner;

public class StudentFileReader {
    public static void main(String[] args) {
        File file = new File("students.txt");
        int c = 0;

        try (Scanner sc = new Scanner(file)) {
            System.out.printf("%-20s %-5s %-15s%n", "Name", "Gpa", "Major");
            while (sc.hasNext()) {
                String first = sc.next();
                String last = sc.next();
                double gpa = sc.nextDouble();
                String major = sc.next();
                String name = first + " " + last;
                System.out.printf("%-20s %-5.2f %-15s%n", name, gpa, major);
                c++;
            }
            System.out.println("Total Students: " + c);
        } catch (FileNotFoundException e){
            System.out.println("File not found!");
        }
    }
}