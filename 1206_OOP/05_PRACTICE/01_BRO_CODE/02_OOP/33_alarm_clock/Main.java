import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;

        try (Scanner scanner = new Scanner(System.in)) {
            while (alarmTime == null) {
                System.out.print("Enter an alarm time (HH:mm:ss): ");
                if (!scanner.hasNextLine()) {
                    return;
                }
                String input = scanner.nextLine().trim();
                try {
                    alarmTime = LocalTime.parse(input, formatter);
                    System.out.println("Alarm set for " + alarmTime.format(formatter));
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid format. Please use HH:mm:ss.");
                }
            }
        }

        while (LocalTime.now().isBefore(alarmTime)) {
            try {
                Thread.sleep(250);
                System.out.println("Current time: " + LocalTime.now().format(formatter));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("*ALARM NOISE* Time reached: " + alarmTime.format(formatter));
    }
}
