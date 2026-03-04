package OOPs.Abstraction.complete100;

public interface Animal {
    void eat();
    void run();
}
class Dog implements Animal{
    public void eat(){
        System.out.println("EAting...");
    }
    public void run(){
        System.out.println("Running..");
    }
}
class Driver{
    public static void main(String[] args ){
        Dog d = new Dog();
    }
}
