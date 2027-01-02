package org.mealplanner.console;

import java.util.Scanner;

public class Prompter {
    private static Scanner scanner = new Scanner(System.in);

    public static int getNumericInput() {
        return Integer.parseInt(scanner.nextLine());
    }

    public static void exitPrompt() {
        IO.print("Vill du avsluta programmet? (Y/n): ");
        String response = scanner.nextLine();

        if (response.trim().equalsIgnoreCase("Y")) {
            System.out.println("Programmet avslutat");
            System.exit(0);
        }
    }
}
