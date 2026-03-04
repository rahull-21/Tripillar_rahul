package OOPs.Abstraction.complete100.multiiinheritance;

interface Mom {
    void cook ();
}
interface Dad{
    void cook();
}
class Child implements Mom, Dad{
    public void cook() {
        System.out.println("soonnnnaaa....");
    }
}

class Driver {
    public static void main(String[] args) {

        Child c = new Child();
        c.cook();
    }

}
