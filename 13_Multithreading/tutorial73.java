//Constructor from thread class
class MyThr extends Thread{
    MyThr(String name){
        super(name);
    }

    public void run(){
        // int i=0;
        System.out.println("Thank you!!!");
        // while(true){
        //     System.out.println("I am a thread!!!");
        // }
    }
}

public class tutorial73 {
    public static void main(String[] args) {
        MyThr m=new MyThr("junaid");
        MyThr m1=new MyThr("Zafar Ali");
        m.start();
        m1.start();
        System.out.println("The id of the thread1 m is "+ m.threadId());
        System.out.println("The id of the thread1 m is "+ m.getName());
        //not needed to use use instead of this use threadId()
        // System.out.println("The id of the thread m is "+ m.getId());

        System.out.println("The id of the thread2 m is "+ m1.threadId());
        System.out.println("The id of the thread2 m is "+ m1.getName());
        
    }
}
