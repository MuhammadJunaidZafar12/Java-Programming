
//enhanced switch case 
import java.util.Scanner;

public class tutorial18 {
    public static void main(String[] args) {
        int var;
        System.out.println("Enter your age: ");
        Scanner sc1 = new Scanner(System.in);
        var = sc1.nextInt();
        // new method of switch case enhanced switch
        switch (var) {
            case 18 -> {
                System.out.println("You are going to become an adult.");
                // break;
            }

            case 23 -> {
                System.out.println("Y ou are going to join a job!");
                // break;
            }

            case 60 -> {
                System.out.println("You are going to get retired!");
                // break;
            }

            default -> {
                System.out.println("Enjoy your life!");
                // break;
            }
        }

        // int age;
        // System.out.println("Enter your age: ");
        // Scanner sc=new Scanner(System.in);
        // age=sc.nextInt();
        // if(age>56)
        // {
        // System.out.println("You are experienced!");
        // }
        // else if(age>46)
        // {
        // System.out.println("You are semi-experienced!");
        // }
        // else if(age>36)
        // {
        // System.out.println("You are semi experienced!");
        // }
        // else
        // {
        // System.out.println("You are not experienced!");
        // }
    }
}
