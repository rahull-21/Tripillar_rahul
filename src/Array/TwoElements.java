package Array;

public class TwoElements {
    public static void main(String[] args) {

        int[] arr = {4, 8, 10, 83, 1, 77};
        int target = 87;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Numbers: " + arr[i] + " " + arr[j]);
                    System.out.println("Indices: " + i + " " + j);
                }
            }
        }
    }
}