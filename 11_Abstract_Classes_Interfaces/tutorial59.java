//Polymorphism

interface Camera2 {
    // The methods are in interface class are default public access modifier
    public void takeSnap();// public

    void recordVedio();// default public
    
    private void greet() {

        System.out.println("Assalam-o-alaikum");
    }

    default void record4KVedio() {
        greet();
        System.out.println("recording 4k vedio....");
    }
}

/*
 * Wifi
 */
interface Wifi2 {

    String[] getNetwork();

    void connectToNetwork(String network);

}


class cellPhone2 {
    void callNumber(int phonenumber) {
        System.out.println("Calling " + phonenumber);
    }

    void pickCall() {
        System.out.println("Connecting... ");
    }

}

class MySmartPhone2 extends cellPhone2 implements Wifi2, Camera2 {

    // All methods of all interface classes must define in this class
    @Override
    public void takeSnap() {
        System.out.println("You are taking snaps...");
    }

    @Override
    public void recordVedio() {
        System.out.println("You are recording vedio...");
    }

    @Override
    public String[] getNetwork() {// this returns the array of string
        System.out.println("Getting list of networks...");
        String[] networkList = { "Junaid", "Ali", "Zaid" };
        return networkList;
    }

    @Override
    public void connectToNetwork(String network) {
        System.out.println("Connecting...");
    }
}

public class tutorial59 {
    public static void main(String[] args) {
        Camera2 cam1=new MySmartPhone2(); //This only access the camera 
        // class methods because the referance is created by camera class...
        // cam1.getNetwork();//--> Not Allowed
        cam1.record4KVedio();
        MySmartPhone2 sm=new MySmartPhone2();
        sm.getNetwork();
        sm.callNumber(0);
        sm.pickCall();

    }
}