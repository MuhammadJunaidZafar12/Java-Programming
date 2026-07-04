// Constructor in Inheritance 
/**
 * Base1
 */
class Base1 {

    public int x;

    public Base1() {
        System.out.println("ma ik constructor hoon");
    }

    public Base1(int a) {
        System.out.println("ma ik overloaded constructor hoon " + a);
    }

}

class Derived1 extends Base1 {
    public int y;

    public Derived1() {
        // super(0);
        System.out.println("ma derived class ka constructor hoon");
    }

    public Derived1(int x, int y) {

        super(x);
        System.out.println("ma derived class ka overloaded constructor hoon" + y);

    }
}

class ChildOfDerived extends Derived1 {
   
    public ChildOfDerived() {
        System.out.println("I am the constructor of the child class");
    }

    public ChildOfDerived(int x, int y, int z)
    {
        super(x,y);
        System.out.println("ma derived class ka overloaded constructor hoon" + z);

    }

}

public class tutorial46 {
    
    public static void main(String[] args) {

        // Base1 b=new Base1();
        // Derived1 d = new Derived1();
        // Derived1 d1 = new Derived1(4, 5);
        // ChildOfDerived child=new ChildOfDerived(12,13,15);
        
        
    }
}
