//Recursion

public class tutorial34 {

    // fectorial(n) = n * (n-1) *...1
    // fectorial(5)=5 * 4 * 3 * 2 * 1 =120

    // static int fectorial(int n)
    // {
    // if(n==0||n==1)
    // {
    // return 1;
    // }
    // else if(n>1)
    // {
    // return n*fectorial(n-1);
    // }
    // else
    // {
    // System.out.println("Fectorial of Negative value is not valid!!! ");
    // return 0;
    // }
    static int fectorial_itrative(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else if (n > 1) {
            int product = 1;
            for (int i = 1; i <= n; i++) {
                product *= i;
            }
            return product;
        } else {
            System.out.println("Fectorial of Negative value is not valid!!! ");
            return 0;
        }
    }

    public static void main(String[] args) {
        int n = 5;
        // System.out.println("Factorial is: " + fectorial(n));
        System.out.println("Factorial is: " + fectorial_itrative(n));

    }
}
