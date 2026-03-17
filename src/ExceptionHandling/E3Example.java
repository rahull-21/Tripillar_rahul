package ExceptionHandling;

public class E3Example {
    public static void main(String[] args) {
        try{
            int balance = 20000;
            int withdraw = 100000;
            if(withdraw>balance){
                throw new ArithmeticException("You Are Poor");
            }
            System.out.println("Withdraw Successful");
        }
        catch (ArithmeticException e)
        {
            System.out.println("Exception Caught:" + e.getMessage());
        }
    }
}

