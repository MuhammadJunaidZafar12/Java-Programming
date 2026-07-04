//functions and methods

public class tutorial32 {

    static void foo()
    {
        System.out.println("Good morning bro!");
    }

    static void foo(int a)
    {
        System.out.println("Good morning "+ a + " Bro! ");
    }

    static void foo(int a,int b)
    {
        System.out.println("Good morning bro!" + a);
        System.out.println("Good morning bro!" + b);

    }
    static void change(int a) {
        a = 98;
    }

    static void change2(int[] arr) {
        arr[0] = 100;
    }

    static void tellJoke() {
        System.out.println("Hi");
    }

    public static void main(String[] args) {
        // tellJoke();

        // Case 1: Changing the integer (not changed by this method)
        // int x=45;
        // change(x);
        // System.out.println("The value of x after running change is: " + x);

        // Case 2: Changing the array integer (not changed by this method)
        // int[] marks = { 52, 73, 77, 89, 98, 94 };
        // change2(marks);
        // System.out.println("The value of x after running change is: " + marks[0]);

        //method Overloading
        foo();
        foo(3000);
        foo(0, 0);
    }
}
