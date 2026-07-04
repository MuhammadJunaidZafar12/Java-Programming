//Exception class

import java.util.Scanner;

class MyException extends Exception {
    @Override
    public String toString() {
        return "I am toString()";
    }

    @Override
    public String getMessage() {
        return "I am getMessage()";
    }
}

public class tutorial83 {
    public static void main(String[] args) {
        int a;

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter the value of a: ");
            a = sc.nextInt();
        }
        if (a < 99) {
            try {
                // throw new MyException();
                throw new ArithmeticException("Exception occour");
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println(e.toString());
                System.out.println(e);
                e.printStackTrace();  //Find the line where the exception found
                System.out.println("End");
            }
        }
    }
}
