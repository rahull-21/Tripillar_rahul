package CollectionFrameworks;

import java.util.HashMap;
public class HashMaps {
    public static void main() {
        HashMap<Integer, String> map = new HashMap<>();

        //put()
        map.put(1,"Apple");
        map.put(2,"Mango");
        map.put(3,"Orange");

        System.out.println(map);

        //get()
        System.out.println(map.get(2));

        //contains()
        System.out.println("Contains key 3?"+ map.containsKey(3));

        //remove()
        map.remove(1);
        System.out.println(map);
    }
}
