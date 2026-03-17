package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArraySubsets {
    static void ArraySubsets(int[] arr, int index, List<Integer> current) {
        if (index == arr.length) {
            System.out.println(current);
            return;
        }
        // Adding the element
        current.add(arr[index]);              // include element
        ArraySubsets(arr, index + 1, current);
        current.remove(current.size() - 1);
        ArraySubsets(arr, index + 1, current);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int index = 0 ;

        ArraySubsets(arr,index, new ArrayList<>());
    }
}
