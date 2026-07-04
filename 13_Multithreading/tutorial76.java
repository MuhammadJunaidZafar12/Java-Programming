// Exercise

class threads1 extends Thread{
    @Override
    public void run(){
        int i=0;
        while(i<5000){
            try{
                Thread.sleep(200);
            }
            catch(Exception e){
                System.out.println(e);
            }
            System.out.println("Good morning...");
            i++;
        }
    }
}

class threads2 extends Thread{
    @Override
    public void run(){
        // int i=0;
        // while(i<5000){
        //     try{
        //         Thread.sleep(200);
        //     }
        //     catch(Exception e){
        //         System.out.println(e);
        //     }
        //     System.out.println("Welcome...");
        //     i++;
        //}
    }
}

public class tutorial76 {
    public static void main(String[] args) {
        threads2 t2=new threads2();
        threads1 t1 =new threads1();
        // t1.setPriority(6);
        // t2.setPriority(9);
        System.out.println(t1.getPriority());
        System.out.println(t2.getPriority());
        System.out.println(t2.getState());
        // t1.start();
        t2.start();
        System.out.println(t2.getState());
        //use of currentThread
        System.out.println(Thread.currentThread().getState());

    }
}
