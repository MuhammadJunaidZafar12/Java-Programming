//thread methods
class MyNewThr1 extends Thread{

    public void run(){
        int i=0;
        while(i<5000){
            System.out.println("Thank you ");
            //print the iteration after miliseconds
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            i++;
        }
    }
}

class MyNewThr2 extends Thread{

    public void run(){
        int i=0;
        while(i<5000){
            System.out.println("My Thank you ");
            i++;
        }
    }
}
public class tutorial75 {
    public static void main(String[] args) {
        MyNewThr1 t1=new MyNewThr1();
        MyNewThr2 t2=new MyNewThr2();
        t1.start();
        //print the iterations of t1 first then t2
        // try{
        //     t1.join();
        // }
        // catch(Exception e){
        //     System.out.println(e);
        // }
        t2.start();
    }
}
