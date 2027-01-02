package org.mealplanner.console;

public class Printer {

    public static void displayMainMenu() {
        IO.println("Gör ditt val genom att knappa in respektive siffra:");
        IO.println(
                """
                1. Se kalender
                2. Ändra i kalender (lägg till eller uppdatera eller ta bort planering)
                3. Inställningar
                4. Avsluta
                """
        );
    }

    public static void displayIntro() {
        IO.println("Välommen till Meal Planner!\n");
    }
}
