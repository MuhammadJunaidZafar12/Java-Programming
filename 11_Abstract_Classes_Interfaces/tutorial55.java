//interface classes

/**
 * Bicycle
 */
interface Bicycle {
    // if we not use final keyword then it also final we cannot change
    // the value of x in interface class
    // All properties are final in interface class
    final int x = 45;

    void applyBrake(int decrement);

    void speedUp(int increment);
}

interface HornBicycle {

    void blowHornK3g();

    void blowHornBike();
}

/**
 * AvonCycle
 */
class AvonCycle implements Bicycle, HornBicycle {
    @Override
    public void applyBrake(int decrement) {
        System.out.println("Applying Brake");
    }

    @Override
    public void speedUp(int increment) {
        System.out.println("Speeding Up");
    }
    @Override
    public void blowHornK3g() {
        System.out.println("hiiiiiiiiiiiiii");
    }
    @Override
    public void blowHornBike() {
        System.out.println("niiiiiiiiiiiiiiii");
    }

}

public class tutorial55 {
    public static void main(String[] args) {
        AvonCycle cycle = new AvonCycle();
        cycle.applyBrake(1);
        // This cannot be modifiable
        // cycle.x=49;
        cycle.blowHornK3g();
        cycle.blowHornBike();

    }
}
