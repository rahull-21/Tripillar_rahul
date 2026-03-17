package CollectionFrameworks;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add("1");
        list.add("2");
        list.add("3");

        System.out.println("Linked List: " + list);

        list.remove("1");
        System.out.println("After removing: " + list);

        System.out.println("First Element: " + list.getFirst());
        System.out.println("Last Element: " + list.getLast());
    }
}
