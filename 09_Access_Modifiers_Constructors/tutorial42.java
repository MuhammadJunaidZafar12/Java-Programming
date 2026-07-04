class MyMainEmployee {
    private int id;
    private String name;

    // public MyMainEmployee() {
    //     id=45;
    //     name="IBRAHIM";
    // }

    public MyMainEmployee(String name,int id) {
        this.id=id;
        this.name=name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setID(int id) {
        this.id = id;
    }

    public int getID() {
        return id;
    }

}

public class tutorial42 {

    public static void main(String[] args) {
        MyMainEmployee obj = new MyMainEmployee("Your-Name",225346);
        // obj.setName("junaid");//We can also use constructor instead of calling functions
        // obj.setID(123);
        System.out.println(obj.getName());
        System.out.println(obj.getID());
    }
}
