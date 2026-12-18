import java.util.Scanner;

public class InputHelper {

    public static int readInt(Scanner sc) {

        while (!sc.hasNextInt()) {

            System.out.println("Invalid Input! Enter a number.");
            sc.next();
        }

        return sc.nextInt();
    }

    public static double readDouble(Scanner sc) {

        while (true) {

            if (sc.hasNextDouble()) {

                double value = sc.nextDouble();

                if (Double.isFinite(value)) {
                    return value;
                }

            } else {

                sc.next();
            }

            System.out.println("Invalid Input! Enter a valid number.");
        }
    }
}