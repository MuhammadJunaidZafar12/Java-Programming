//Prectise abstrect and interface classes

abstract class Pen {
    abstract void write();

    abstract void reFill();

}

class FountainPen extends Pen {
    @Override
    void write() {
        System.out.println("You are writing with pen...");
    }

    @Override
    void reFill() {
        System.out.println("You can refill the pen...");
    }

    void changeNib() {
        System.out.println("You are changing the nib....");
    }
}

class Monkey {
    void jump() {
        System.out.println("Jumping a monkey");
    }

    void bite() {
        System.out.println("Biting...");
    }
}

interface BasicAnimal {
    void eat();

    void sleep();
}

class Human extends Monkey implements BasicAnimal {
    void speak() {
        System.out.println("Hello Sir...");
    }

    public void eat() {
        System.out.println("Eating...");
    }

    public void sleep() {
        System.out.println("Sleeping...");
    }
}

public class tutorial60 {
    public static void main(String[] args) {
        // Q1+Q2
        FountainPen pen = new FountainPen();
        pen.changeNib();

        // Q3
        Human h = new Human();
        h.sleep();
        Monkey m1=new Human();
        // m1.speak();// --> cannot use speak method because the reference is monkey which does not have speak method
        m1.bite();
        m1.jump();
        BasicAnimal b1=new Human();
        // b1.speak();// error
        b1.sleep();
        b1.eat();
    }
}
