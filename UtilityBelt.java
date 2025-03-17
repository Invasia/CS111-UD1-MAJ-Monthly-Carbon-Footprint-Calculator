import java.util.Scanner;

public class UtilityBelt {
    private static Scanner scanner = new Scanner(System.in);

    public static int readInt(String prompt, int min, int max) {
        int value;
        do {
            System.out.print(prompt + " (" + min + " to " + max + "): ");
            value = scanner.nextInt();
        } while (value < min || value > max);
        return value;
    }

    public static String readString(String prompt, int min, int max) {
        String value;
        do {
            System.out.print(prompt + " (" + min + " to " + max + " characters): ");
            value = scanner.next();
        } while (value.length() < min || value.length() > max);
        return value;
    }
}