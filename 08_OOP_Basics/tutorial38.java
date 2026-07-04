//Custom class
//A java program have only 1 public class

/**
 * Employee
 */
class Employee {
    int id;
    String name = new String();
    int sallary;

    public void print() {
        System.out.println("My ID is: " + id);
        System.out.println("My name is:" + name);
    }

    public int getsallary()
    {
        return sallary;
    }

}

public class tutorial38 {
    public static void main(String[] args) {
        System.out.println("This is costom class!");

        Employee junaid = new Employee(); // instance or object of class
        Employee faizan = new Employee(); // instance or object of class
        //junaid Details
        junaid.id = 12;
        junaid.name = "Junaid";
        junaid.sallary=34;
        int x=junaid.getsallary();
        System.out.println(x);
        // Printing the Attributes
        junaid.print();
        // System.out.println("My ID is: "+junaid.id);      //this is not easy way to display the information
        // System.out.println("My name is:"+junaid.name);

        //faizan Details
        faizan.id=17;
        faizan.name="Faizan";
        faizan.sallary=12;
        int y=faizan.getsallary();
        System.out.println(y);
        faizan.print();

    }
}
