//finally -->must finally code execute in the program

import java.util.Scanner;

public class tutorial85 {

    public static int sum() {
        try {

            int a = 150;
            int b = 10;
            int c = a / b;
            return c;
            // another method to sedtr the exception
            // if(b==0){
            // throw new Exception();
            // }

        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Exception");
        }

        finally {

            System.out.println("This is the end of the program!");

        }
        return 0;
    }

    public static void main(String[] args) {

        System.out.println(sum());
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("Enter first number: ");
                int a = sc.nextInt();
                System.out.println("Enter first number: ");
                int b = sc.nextInt();
                try {
                    int c = a / b;
                    System.out.println(c);
                    break;
                } catch (Exception e) {
                    System.out.println("Please enter the valid intiger..");
                }

                finally {
                    System.out.println("End the iterations...");
                }

                // we also use try with finally
                /*
                 * try{
                 * 
                 * }
                 * finally{
                 * 
                 * }
                 */
            }
        }

    }
}
