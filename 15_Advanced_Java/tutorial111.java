import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class tutorial111 {
    public static void main(String[] args) {

        /*
         * Syntax
         * File newFile = new File("tutorial111CWH.txt");
         * try
         * {
         * newFile.createNewFile();
         * }
         * catch (IOException e)
         * {
         * System.out.println("Unable to create this file. ");
         * e.printStackTrace();
         * }
         * 
         * // code to write a file
         * 
         * try (FileWriter fileWriter = new FileWriter("tutorial111CWH.txt"))
         * {
         * fileWriter.write("This is our first file from this java course\nNo worries...");
         * fileWriter.close();
         * } catch (IOException e) {
         * e.printStackTrace();
         * }
         * 
         * 
         * 
         * // code to read a File
         * File myFile = new File("tutorial111CWH.txt");
         * try (Scanner sc = new Scanner(myFile)) {
         * while (sc.hasNextLine()) {
         * String line = sc.nextLine();
         * System.out.println(line);
         * }
         * sc.close();
         * 
         * } catch (FileNotFoundException e) {
         * e.printStackTrace();
         * }
         */

        // Deleting a file
        /*
         * File myFile = new File("tutorial111CWH.txt");
         * if(myFile.delete()){
         * System.out.println("File is deletd..." + myFile.getName());
         * }
         * else
         * {
         * System.out.println("Some problem occures while deleting..");
         * }
         */
    }
}
