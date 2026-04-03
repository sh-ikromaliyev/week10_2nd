import java.io.*;
import java.util.Date;

public class FileLogger {
    public static void writeLog(String filename, String message){
        PrintWriter writer = null;

        try{
            writer = new PrintWriter(filename);
            writer.println(new Date() + " - " + message);
            throw new RuntimeException("Error");
        } catch (IOException e){
            System.out.println("IO error");
        } finally {
            if(writer != null){
                writer.close();
                System.out.println("Closed");
            }
        }
    }

    public static void main(String[] args){
        try{
            writeLog("log.txt", "123");
        } catch (RuntimeException e){
            System.out.println(e.getMessage());
        }
    }
}
