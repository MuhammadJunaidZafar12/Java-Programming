//making thread using the extention of thread class 
class MyThread1 extends Thread{
    @Override
    public void run(){
        int i=0;
        while (i<4000) {
            System.out.println("My thread is running!");
            System.out.println("i am happy!");
            i++;   
        }
    }
}


class MyThread2 extends Thread{
    @Override
    public void run(){
        int i=0;
        while (i<4000) {
            System.out.println("My thread2 is running!");
            System.out.println("i am sad!");
            i++;
        }
    }
}

public class tutorial70 {
    public static void main(String[] args) {
        MyThread1 t1=new MyThread1();
        MyThread2 t2=new MyThread2();
        t1.start();
        t2.start();
        
    }
}
