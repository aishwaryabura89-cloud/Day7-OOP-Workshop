import java.util.Scanner;

public class Stopwatch {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== STOPWATCH =====");

        System.out.println("Press Enter to START the stopwatch.");
        scanner.nextLine();

        long startTime = System.currentTimeMillis();

        System.out.println("Stopwatch started!");

        System.out.println("Press Enter to STOP the stopwatch.");
        scanner.nextLine();

        long stopTime = System.currentTimeMillis();

        long elapsedTime = stopTime - startTime;

        double elapsedSeconds = elapsedTime / 1000.0;

        System.out.println("Stopwatch stopped!");
        System.out.println("Elapsed time: " + elapsedSeconds + " seconds");

        scanner.close();
    }
}