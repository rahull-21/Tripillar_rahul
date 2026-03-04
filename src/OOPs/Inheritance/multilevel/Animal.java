package OOPs.Inheritance.multilevel;

public class Animal {
    void eat() {
        System.out.println("eating..");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Barking..");
    }
}
class Puppy extends Dog{
    void sleep(){
        System.out.println("sleeping...");
    }
}
class Driver{
    public static void main(String[] args){
        Animal a = new Animal();
        a.eat();

        Dog d = new Dog();
        d.bark();
        d.eat();

        Puppy p = new Puppy();
        p.sleep();
        p.eat();
        p.bark();
    }
}