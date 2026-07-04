//thread periority....

class MyThr1 extends Thread{
    MyThr1(String name){
        super(name);
    }

    public void run(){
        int i=0;
        while(i<500){
            System.out.println("Thank you "+this.getName());
            i++;
        }
    }
}

public class tutorial74 {
    public static void main(String[] args) {

        MyThr1 m1=new MyThr1("junaid1");
        MyThr1 m2=new MyThr1("junaid2");
        MyThr1 m3=new MyThr1("junaid3");
        MyThr1 m4=new MyThr1("junaid4");
        MyThr1 m5=new MyThr1("junaid5 (most important)");
        m1.setPriority(Thread.MIN_PRIORITY);
        m2.setPriority(Thread.MIN_PRIORITY);
        m3.setPriority(Thread.MIN_PRIORITY);
        m4.setPriority(Thread.MIN_PRIORITY);
        m5.setPriority(Thread.MAX_PRIORITY);

        m1.start();
        m2.start();
        m3.start();
        m4.start();
        m5.start();

    }
}
