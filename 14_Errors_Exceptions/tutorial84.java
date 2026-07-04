class NegativeRadiusException extends Exception {
    @Override
    public String toString() {
        return "Radius cannot be negative!";
    }

    @Override
    public String getMessage() {
        return "Radius cannot be negative!";
    }
}


public class tutorial84 {
    public static double area(int r) throws NegativeRadiusException{
        if(r<0){
            throw new NegativeRadiusException();    
        }
        double result = Math.PI * r * r;
        return result;
    }

    public static int divide(int a, int b) throws ArithmeticException {
        // made by junaid

        int result = a / b;
        return result;

    }

    public static void main(String[] args) {
        // zeeshan--> uses divide function created by junaid
        try {

            // int c = divide(15, 0);
            // System.out.println("The division is: " + c);
            double ar=area(-6);
            System.out.println(ar);

        } 
        catch (NegativeRadiusException e) {

            System.out.println("Exception");
            System.out.println(e.getMessage());

        }
    }
}
