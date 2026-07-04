// member functions

public class tutorial31 {

    // int logic(int x, int y) //non static
    static int logic(int x, int y) //static method
    {
        int z;
        if(x>y)
        {
            z=x+y;
            // return z; 
        }
        else
        {
            z=(x+y)*5;
            // return z;
        }

        return z;
    }

    public static void main(String[] args) {
        int a=5;
        int b=7;
        //method invocation using object creation
        // tutorial31 obj=new tutorial31();//This is the method to access the non static methods
        // int c=obj.logic(a, b);
        int c=logic(a, b);
        System.out.println(c);
    }
}
