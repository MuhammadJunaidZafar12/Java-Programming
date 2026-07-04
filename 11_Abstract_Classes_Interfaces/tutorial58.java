//Inheritance in interface

/**
 * SampleInterface
 */

interface SampleInterface {
    void meth1();

    void meth2();

}

/**
 * ChildSampleInterface
 * A class cannot inherite a interface class
 * class ChildSampleInterface extends SampleInterface{ //--> gives an error
 */
interface ChildSampleInterface extends SampleInterface {
    void meth3();

    void meth4();

}

class MySampleClass implements ChildSampleInterface {
    @Override
    public void meth1() {
        System.out.println("This is meth1...");
    }

    @Override
    public void meth2() {
        System.out.println("This is meth2...");
    }

    @Override
    public void meth3() {
        System.out.println("This is meth3...");
    }

    @Override
    public void meth4() {
        System.out.println("This is meth4...");
    }

}

public class tutorial58 {
    public static void main(String[] args) {
        MySampleClass obj=new MySampleClass();
        obj.meth1();
        obj.meth2();
        obj.meth3();
        obj.meth4();
    }
}
