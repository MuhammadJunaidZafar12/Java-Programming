// runnable

class MyThreadRunable1 implements Runnable {
    @Override
    public void run(){
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");
        System.out.println("I am a thread not threat 1!");

    }
    
    
}

class MyThreadRunable2 implements Runnable {
    @Override
    public void run(){
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");
        System.out.println("I am a thread not threat 2!");

    }

}
public class tutorial71 {
    public static void main(String[] args) {
        MyThreadRunable1 bullet1=new MyThreadRunable1();
        Thread gun1=new Thread(bullet1);
        MyThreadRunable2 bullet2=new MyThreadRunable2();
        Thread gun2=new Thread(bullet2);
        gun1.start();
        
        gun2.start();
    }
}
