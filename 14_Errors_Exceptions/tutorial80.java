public class tutorial80 {
    public static void main(String[] args) {
        int a=6000;
        int b=0;
        // without Try catch block
        // int c=a/b;
        // System.out.println("The result is "+ c);

        //with try catch block
        try{
            int c=a/b;
            System.out.println("The result is "+ c);

        }
        catch(Exception e){
            System.out.println("We faild to divide.Reason: You are dividing by zero... ");
            // System.out.println(e);
        }
        System.out.println("End of the program... ");
    }
}
