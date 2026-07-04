//packages 
//one way to acces the class using header
// import java.util.*;//Import all the classes... 
// import java.util.Scanner;//--> Another way to access a class

// import java.util.Scanner;  //These are called built in packages

public class tutorial65 {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        java.util.Scanner sc=new java.util.Scanner(System.in);
        int a=sc.nextInt();
        System.out.println("This is my scanner class containing int " + a);
    }
}
