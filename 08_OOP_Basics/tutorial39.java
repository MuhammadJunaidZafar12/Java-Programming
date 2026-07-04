//Solution 8

/**
 * Employee
 */
class Employee1 {
    int sallary;
    String name;
    public int getsallary()
    {
        return sallary;
    }

    public void setName(String n)
    {
        name=n;
    }
    public String getName()
    {
        return name;
    }
    
}

public class tutorial39 {
    public static void main(String[] args) {
        
        //Problem 1
        Employee1 junaid = new Employee1();
        junaid.setName("Junaid");
        System.out.println(junaid.getName());
        
        junaid.sallary=120;
        System.out.println(junaid.getsallary());
    }
}
