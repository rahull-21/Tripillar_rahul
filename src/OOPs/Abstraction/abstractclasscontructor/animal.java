package OOPs.Abstraction.abstractclasscontructor;

abstract class animal {
    animal(){
        System.out.println("Animal Constructor");
    }
}
class Dog extends animal{
    Dog(){
        System.out.println("Dog Constructor");
    }

}
class Driver {
    public static void main(String[] args) {
        Dog d = new Dog();
        

    }
}