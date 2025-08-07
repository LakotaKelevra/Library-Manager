package utils;

import java.util.Scanner;

public class InputUtils {

     public static String askNonEmptyString(Scanner scanner, String message) {
        String input= "";
        while(input.isEmpty()) {
            System.out.println(message);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Il campo non può essere vuoto.");
            }
        }
        return input;
    }


    public static int askPositiveInteger(Scanner scanner, String message) {
        int input = 0;
        while (input <= 0) {
            System.out.println(message);
            String line = scanner.nextLine().trim();
            try {
                input = Integer.parseInt(line);
                if (input <= 0) {
                    System.out.println("Il valore deve essere maggiore di zero.");
                }
            } catch (Exception e) {
                System.out.println("Devi inserire un numero.");
            }
        }
        return input;
    }

    public static int askPositiveInteger(Scanner scanner, String message, int max) {
        int input = 0;
        while (input <= 0 || input >= max) {
            System.out.println(message);
            String line = scanner.nextLine().trim();
            try {
                input = Integer.parseInt(line);
                if (input <= 0 || input >= max) {
                    System.out.println("Il valore deve essere maggiore di zero e minore di " + max + ".");
                }
            } catch (Exception e) {
                System.out.println("Devi inserire un numero.");
            }
        }
        return input;
    }
    
}
