class Mammals {
    void mam() {
        System.out.println("Inside Mammals Class");
    }
}

// child class
class Lion extends Mammals {
    void roar() {
        System.out.println("Inside Lion class");
    }
}

// another child class
class Human extends Mammals {
    void hum() {
        System.out.println("Inside Human");
    }
}

class Main {
    public static void main(String[] args) {

        Lion obj1 = new Lion();   // object of Lion
        obj1.roar();
        obj1.mam();

        Human obj2 = new Human(); // object of Human
        obj2.hum();
        obj2.mam();
    }
}
