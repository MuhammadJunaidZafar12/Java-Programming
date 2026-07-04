//Nested try catch

import java.util.Scanner;

public class tutorial82 {
    public static void main(String[] args) {
        while(true){
        int []marks=new int[3];
        marks[0]=7;
        marks[1]=56;
        marks[2]=43;
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the index of array");
            int index=sc.nextInt();
            try{
                System.out.println("Welcome to video no 82");
                try{

                    System.out.println(marks[index]);
                    break;
                }
                catch(ArrayIndexOutOfBoundsException e){
                    System.out.println("Sorry, this index does not exist ");
                    System.out.println("Exception in level 2");

                }
                
            }
            catch(Exception e){
                System.out.println("Exception in level 1");

                }
        }
        }
    }
}
