package ExceptionHandling;

public class InvalidException extends RuntimeException {
    InvalidException(String msg) {
        super(msg);
    }
}

class Driver {
    static void checkGender(String gender) {
        if (!gender.equalsIgnoreCase("male")) {
            throw new InvalidException("Invalid gender: Must be male.");
        }

        System.out.println("You are eligible!");
    }
    public static void main(String[] args) {
        checkGender("female");
    }
}