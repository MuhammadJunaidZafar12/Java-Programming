//Defaults  Methods
/*
 * Camera
 */
interface Camera {
    // The methods are in interface class are default public access modifier
    public void takeSnap();// public

    void recordVedio();// default public
    /*
     * Only we define the default methods in interface class other methods are not
     * allowed
     * And also we override the defoult methods in the next class who attach with
     * this class then
     * the default methods not evaluated
     */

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
interface Wifi {

    String[] getNetwork();

    void connectToNetwork(String network);

}

class cellPhone {
    void callNumber(int phonenumber) {
        System.out.println("Calling " + phonenumber);
    }

    void pickCall() {
        System.out.println("Connecting... ");
    }

}

class MySmartPhone extends cellPhone implements Wifi, Camera {

    // All methods of all interface classes must define in this class
    @Override
    public void takeSnap() {
        System.out.println("You are taking snaps...");
    }

    @Override
    public void recordVedio() {
        System.out.println("You are recording vedio...");
    }

    // Your choice to override or not the default methods
    // @Override
    // public void record4KVedio() {
    // System.out.println("recording 4k vedio in snap....");
    // }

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

public class tutorial57 {
    public static void main(String[] args) {
        MySmartPhone ms = new MySmartPhone();
        ms.record4KVedio();
        // ms.greet();// --> throws an error
        String[] arr = ms.getNetwork();
        for (String item : arr) {
            System.out.println(item);
        }

    }
}
