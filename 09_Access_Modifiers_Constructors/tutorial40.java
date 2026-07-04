//Access modifier

/**
 * MyEmployee
 */
class MyEmployee {
    private int id;
    private String name;
    
    public void setName(String name)
    {
        this.name=name;
    }
    public String getName()
    {
        return name;
    }

    public void setID(int id)
    {
        this.id=id;
    }
    public int getID()
    {
        return id;
    }

}

public class tutorial40 {
    public static void main(String[] args) {
        MyEmployee object=new MyEmployee();

        // object.id=123;//private attributes are not accessible
        // object.name="Junaid";

        object.setID(123);
        System.out.println(object.getID());
        object.setName("Junaid");
        System.out.println(object.getName());
    }
}
