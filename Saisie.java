import java.util.Scanner;

public class Saisie {
    private static Scanner scanner = new Scanner(System.in);

    public static String lireString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public static int lireInt(String message) {
        System.out.print(message);
        return scanner.nextInt();
    }
}

