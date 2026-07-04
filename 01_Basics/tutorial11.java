//Exercise 1 solution

import java.util.Scanner;

public class tutorial11 {
    public static void main(String[] args) {
     
        Scanner sc=new Scanner(System.in);
        int Subject1;
        System.out.println("Enter marks of first subject:");
        Subject1=sc.nextInt();
        
        int Subject2;
        System.out.println("Enter marks of second subject:");
        Subject2=sc.nextInt();

        int Subject3;
        System.out.println("Enter marks of third subject:");
        Subject3=sc.nextInt();

        int Subject4;
        System.out.println("Enter marks of fourth subject:");
        Subject4=sc.nextInt();

        int Subject5;
        System.out.println("Enter marks of fifth subject:");
        Subject5=sc.nextInt();

        float Persontage=(Subject1+Subject2+Subject3+Subject4+Subject5)/(100.0f*5)*100;

        System.out.println(Persontage);
    }
}
