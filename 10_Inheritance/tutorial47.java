//this and super keywords

class EkClass {
    int a;
    EkClass(int a){
        this.a=a;
    }

    EkClass(){}
    public int getA()
    {
        return a;
    }
    public int returnOne() {
        return 1;
    }
}

class Doclass extends EkClass{
    
    Doclass(int a){
        super(a);
        System.out.println("I am a constructor!!!"+this.a);
    }
}

public class tutorial47 {
    public static void main(String[] args) {

        EkClass e=new EkClass(65);
        System.out.println(e.getA());
        Doclass d=new Doclass(5);
        
    }
}
