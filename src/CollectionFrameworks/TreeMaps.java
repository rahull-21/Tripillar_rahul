package CollectionFrameworks;
import java.util.TreeMap;

public class TreeMaps {
    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(3, "Apple");
        map.put(1, "Banana");
        map.put(2, "Mango");

        System.out.println("TreeMap Elements: " + map);

        map.remove(2);
        System.out.println("After removing key 2: " + map);
    }
}