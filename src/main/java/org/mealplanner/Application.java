package org.mealplanner;

import org.mealplanner.console.Printer;

public class Application {
    Navigator navigator;

    public Application(
            Navigator navigator
    ) {
        this.navigator = navigator;
    }

    public void run() {

        Printer.displayIntro();

        navigator.mainMenu();
    }
}
