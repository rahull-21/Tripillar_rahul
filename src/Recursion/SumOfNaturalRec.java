package Recursion;

public class SumOfNaturalRec {
    static int sum(int x){
        if(x==1){
            return 1;
        }
        else {
            return sum(x-1);
        }
    }
    public static void main(String[] args) {

    }
}
