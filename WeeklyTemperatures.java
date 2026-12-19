import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperatures {
    public static void main(String[] args) {
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();

        days.add("Monday");      temperatures.add(62.5);
        days.add("Tuesday");     temperatures.add(64.0);
        days.add("Wednesday");   temperatures.add(61.5);
        days.add("Thursday");    temperatures.add(66.0);
        days.add("Friday");      temperatures.add(68.0);
        days.add("Saturday");    temperatures.add(65.5);
        days.add("Sunday");      temperatures.add(63.0);

        Scanner input = new Scanner(System.in);
        int invalidAttempts = 0;
        final int MAX_INVALID_ATTEMPTS = 3;

        System.out.println("Weekly Average Temperatures (Fahrenheit)");
        System.out.println("Enter Monday through Sunday, 'week', or 'quit'.");

        while (invalidAttempts < MAX_INVALID_ATTEMPTS) {
            System.out.print("Enter day or command: ");
            if (!input.hasNextLine()) {
                System.out.println("Input ended. Goodbye.");
                break;
            }

            String choice = input.nextLine().trim();
            if (choice.equalsIgnoreCase("quit")) {
                System.out.println("Goodbye.");
                break;
            } else if (choice.equalsIgnoreCase("week")) {
                double total = 0.0;
                for (int i = 0; i < days.size(); i++) {
                    System.out.printf("%s: %.1f F%n", days.get(i), temperatures.get(i));
                    total += temperatures.get(i);
                }
                System.out.printf("Weekly average: %.2f F%n", total / temperatures.size());
                invalidAttempts = 0;
            } else {
                int index = -1;
                for (int i = 0; i < days.size(); i++) {
                    if (days.get(i).equalsIgnoreCase(choice)) {
                        index = i;
                        break;
                    }
                }
                if (index >= 0) {
                    System.out.printf("%s: %.1f F%n", days.get(index), temperatures.get(index));
                    invalidAttempts = 0;
                } else {
                    invalidAttempts++;
                    System.out.printf("Invalid entry. Use a day, 'week', or 'quit' (%d of %d).%n",
                            invalidAttempts, MAX_INVALID_ATTEMPTS);
                }
            }
        }
        if (invalidAttempts == MAX_INVALID_ATTEMPTS) {
            System.out.println("Too many invalid entries. Program ended.");
        }
        input.close();
    }
}
