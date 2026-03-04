package OOPs.Abstraction.partial;

import OOPs.hierrachial.Animal;

abstract class animal {
    abstract void eat();

    void run(){
        System.out.println("Running..");
    }
}
class Lion extends Animal{
    void eat(){
        System.out.println("Non-Veg nahh KFC..");
    }
}
class Deer extends Animal{
    void eat(){
        System.out.println("Grass nahh SHARUKH KHAN");
    }
}
class Driver {
    public static void main(String[] args) {
        Lion l = new Lion();
        l.eat();

        Deer d = new Deer();
        d.eat();
    }
}