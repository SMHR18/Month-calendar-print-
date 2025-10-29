import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

public class Day {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = input.nextInt();
        System.out.print("Enter month: ");
        int month = input.nextInt();

        LocalDate date = LocalDate.of(year, month, 1);
        int daysInMonth = date.lengthOfMonth();
        DayOfWeek firstDay = date.getDayOfWeek();

        // Convert month name to proper case (e.g., April)
        String monthName = date.getMonth().toString().substring(0, 1).toUpperCase()
                + date.getMonth().toString().substring(1).toLowerCase();

        System.out.println("Calendar for the month of " + monthName + ", " + year);
        System.out.println();
        System.out.println("Su Mo Tu We Th Fr Sa");

        // Adjust start position so Sunday = 0
        int startPos = firstDay.getValue() % 7;

        // Print spaces before the first day
        for (int i = 0; i < startPos; i++) {
            System.out.print("   ");
        }

        // Print all days of the month
        for (int day = 1; day <= daysInMonth; day++) {
            System.out.printf("%2d ", day);
            if ((day + startPos) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }
}
