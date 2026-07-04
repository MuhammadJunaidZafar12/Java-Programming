//Inheritance
class Base {
    public int x;

    public void printMe() {
        System.out.println("I am a constructor of X!!!");
    }

    public void setX(int y) {
        System.out.println("I am in base and setting x!!!");
        x = y;
    }

    public int getX() {
        return x;
    }
}

/**
 * Derived
 */
class Derived extends Base{

    // int x;
    public int y;

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

}

public class tutorial45 {
    public static void main(String[] args) {
        //creating an object of base class
        // Base base=new Base();
        // base.setX(12);
        // System.out.println(base.getX());

        //creating an object of derived class
        Derived derived=new Derived();
        derived.setX(34);
        System.out.println(derived.getX());

    }
}
