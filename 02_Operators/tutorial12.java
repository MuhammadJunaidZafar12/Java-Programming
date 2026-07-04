
// import java.util.Scanner;
public class tutorial12 {
    public static void main(String[] args) {
    //Solve the expression
         float a=7*49/7+35/7;
         System.out.println(a);

    //Encrypt and decrypt the grades
        char grade='B';
        grade=(char)(grade+8);
        System.out.println(grade);

        grade=(char)(grade - 8);
        System.out.println(grade);
        
    //is user input is greater than 8
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println(a>8);

        //System.out.println(7*49/7+35/7);


    }
}
