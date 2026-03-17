package ExceptionHandling;

import java.util.concurrent.RejectedExecutionException;

public class E3 {
    public static void main(String[] args) {
        int age = 19;
        if(age>=21){
            System.out.println("Access Granted");
        }
        else{
            throw new RejectedExecutionException("YOU ARE GAYC");
        }

    }
}
