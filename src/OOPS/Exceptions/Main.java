package OOPS.Exceptions;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            int a = scanner.nextInt();
            int b = scanner.nextInt();

            if (a == 0) {
                throw new CustomExceptions("Division by Zero is not possible!");
            }
            int ans = b/a;
            System.out.println("Answer is " + ans);
        } catch (CustomExceptions customExceptions) {
            System.out.println("Error happened with message " + customExceptions.getMessage());
        } catch (Exception exception) {
            System.out.println("Caught in general Exception " + exception.getMessage());
        }
    }
}
