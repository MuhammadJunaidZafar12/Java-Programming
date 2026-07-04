//Access Modifier

class c1{
    public int x= 5;
    protected int y=45;
    int z=6;
    private int a=46;
    public void meth1(){
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(a);
    }
}

/**
 * tutorial66
 */
public class tutorial66 {

    public static void main(String[] args) {
        c1 objC1=new c1();
        // objC1.meth1();
        System.out.println(objC1.x);
        System.out.println(objC1.y);
        System.out.println(objC1.z);
        // System.out.println(objC1.a);// Private modifier cannot accessible other than in methods
    }
}
