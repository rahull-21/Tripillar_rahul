package OOPs.hierrachial;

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
class Cat extends Animal{
    void meow(){
        System.out.println("Meowing...");
    }
}
class Driver{
    public static void main(String[]args){
        Animal a = new Animal();
        a.eat();

        Dog d = new Dog();
        d.bark();

        Cat c = new Cat();
        c.meow();
        c.eat();
    }
}
