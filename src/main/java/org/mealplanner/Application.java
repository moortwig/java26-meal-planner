package org.mealplanner;

import org.mealplanner.console.Printer;

import java.util.Scanner;

public class Application {
    Printer printer;
    Scanner scanner;
    Navigator navigator;

    public Application(
            Printer printer,
            Scanner scanner,
            Navigator navigator
    ) {
        this.printer = printer;
        this.scanner = scanner;
        this.navigator = navigator;
    }

    public void run() {

        printer.displayIntro();
        printer.displayMainMenu();

        navigator.mainMenu();
    }
}
