//Dynamic method dispatch
/**
 * One
 */
class Phone {
    public void on(){
        System.out.println("Turning on phone");
    }
    public void great(){
        System.out.println("Good Morning!!!");
    }
    
}

class SmartPhone extends Phone{

    @Override
    public void on(){
        System.out.println("Turning on smart phone");
    }

    public void welcome(){
        System.out.println("Welcome");
    }
}

public class tutorial49 {
    public static void main(String[] args) {
        //Phone obj=new Phone();
        //SmartPhone smob=new SmartPhone();
        // obj.name();

        Phone obj=new SmartPhone();//allowed
        // SmartPhone obj1=new Phone();//not allowed
        obj.great();
        obj.on();
        // obj.welcome();//not allowed
        /*
        if we use the referance of base class and then make an object of derived class then 
        we not allowed to access the derived class methods other than overriden methods
        */
    }
}
