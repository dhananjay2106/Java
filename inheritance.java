interface Walker {
    void walk();
}

interface Swimmer {
    void swim();
}

class Animal {
    protected int lifespan;
    protected String modeOfTransportation;

    Animal(int lifespan, String modeOfTransportation) {
        this.lifespan = lifespan;
        this.modeOfTransportation = modeOfTransportation;
    }

    void display() {
        System.out.println("Lifespan: " + lifespan + " years");
        System.out.println("Transportation: " + modeOfTransportation);
    }
}

class Mammal extends Animal {
    protected int noOfLegs;
    protected String breed;

    Mammal(int lifespan, String transport, int noOfLegs, String breed) {
        super(lifespan, transport);
        this.noOfLegs = noOfLegs;
        this.breed = breed;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Legs: " + noOfLegs);
        System.out.println("Breed: " + breed);
    }
}

class Aquatic extends Animal {
    protected String name;
    protected String modeOfBreathing;

    Aquatic(int lifespan, String transport, String name, String modeOfBreathing) {
        super(lifespan, transport);
        this.name = name;
        this.modeOfBreathing = modeOfBreathing;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Name: " + name);
        System.out.println("Breathing: " + modeOfBreathing);
    }
}

class Fish extends Aquatic implements Swimmer {
    Fish(String name) {
        super(5, "Swimming", name, "Gills");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming.");
    }
}

// Multilevel (Animal -> Mammal -> Dog) + multiple interfaces = hybrid
class Dog extends Mammal implements Walker, Swimmer {
    Dog(String breed) {
        super(13, "Walking", 4, breed);
    }

    @Override
    public void walk() {
        System.out.println(breed + " dog is walking.");
    }

    @Override
    public void swim() {
        System.out.println(breed + " dog is swimming.");
    }
}

public class inheritance {
    public static void main(String[] args) {
        Dog d1 = new Dog("Labrador");
        d1.display();
        d1.walk();
        d1.swim();

        System.out.println();

        Fish f1 = new Fish("Tuna");
        f1.display();
        f1.swim();
    }
}