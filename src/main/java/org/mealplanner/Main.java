import org.mealplanner.Application;
import org.mealplanner.Navigator;
import org.mealplanner.console.Printer;

void main() {
    new Application(
        new Printer(),
        new Scanner(System.in),
        new Navigator()
    ).run();
}
