// Prectise 9
/**
 * Cylinder
 */
class Cylinder {

    private int radius;
    private int hieght;
    
    public void setHieght(int hieght)
    {
        this.hieght=hieght;
    }

    public int getHieght()
    {
        return hieght;
    }

    public void setRadius(int radius)
    {
        this.radius=radius;
    }

    public int getRadius()
    {
        return radius;
    }
}

public class tutorial44 {
    public static void main(String[] args) {
        Cylinder mCylinder=new Cylinder();
        mCylinder.setHieght(12);
        int h=mCylinder.getHieght();
        System.out.println(h);

        mCylinder.setRadius(6);
        System.out.println(mCylinder.getRadius());
    }
}
