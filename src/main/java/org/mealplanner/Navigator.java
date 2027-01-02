package org.mealplanner;

import org.mealplanner.console.Printer;
import org.mealplanner.console.Prompter;

public class Navigator {

    public void mainMenu() {
        boolean doContinue = true;
        while (doContinue) {
            Printer.displayMainMenu();
            IO.print("Val: ");
            int userSelection = Prompter.getNumericInput();
            IO.println();

            switch (userSelection) {
                case 1:
                    IO.println("Placeholder: calendarController.show()"); // calendarController.show();
                    break;
                case 2:
                    // Maybe some other controller? Or get a submenu to narrow down what to update?
                    IO.println("Placeholder: calendarController.update()"); // calendarController.update();
                    break;
                case 3:
                    // Maybe SettingsController?
                    IO.println("Placeholder: calendarController.settings()"); // calendarController.settings();
                    break;
                case 4:
                    Prompter.exitPrompt();
                    break;
                default:
            }
        }
    }
}
