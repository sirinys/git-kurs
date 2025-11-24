public class FizzBuzz {
    public static void main(String[] args)
    {
        fizzBuzz(9, "Testmessage");

    }

    public static void fizzBuzz(int n, String message)
    {

        // check if divisible by both 3 and 5.
        if (n % 3 == 0 && n % 5 == 0) {
            System.out.println("message");
        }

        // check if divisible by 3.
        else if (n % 3 == 0) {
            System.out.println("Fizz");
        }

        // check if divisible by 5.
        else if (n % 5 == 0) {
            System.out.println("Buzz");
        }

        // If not divisible by anything print the number as
        // it is.
        else {
            System.out.println(n);
        }
    }
}
