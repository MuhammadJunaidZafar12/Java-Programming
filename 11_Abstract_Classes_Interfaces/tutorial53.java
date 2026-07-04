//Abstract classes

/*************************** Parent class ********************************/
abstract class Parent2{
    Parent2(){
        System.out.println("i am Parent2 constructor");

    }

    public void sayHello(){
        System.out.println("Hello");
    }

    abstract public void greet();
    abstract public void greet2();
}

/*************************** Child2 class ********************************/
class Child2 extends Parent2{
    @Override
    public void greet(){
        System.out.println("Good Morning");
    }

    @Override
    public void greet2(){
        System.out.println("Good Night");
    }
}


/*************************** Child3 class ********************************/
abstract class Child3 extends Parent2{
    public void th()
    {
        System.out.println("I am good!!!");
    }
}

public class tutorial53 {
    public static void main(String[] args) {
        // Parent2 p=new Parent2(); -- error
        Child2 c=new Child2();
        c.greet();
        c.sayHello();
        // Child3 c2=new Child3();//-- error


    }
}
