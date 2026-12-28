import java.util.Random;
import java.util.Scanner;

public class CouponNumbers {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter the number of distinct coupons: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive number.");
            scanner.close();
            return;
        }

        boolean[] collected = new boolean[n];

        int count = 0;
        int distinctCount = 0;

        while (distinctCount < n) {

            int coupon = random.nextInt(n) + 1;

            count++;

            if (!collected[coupon - 1]) {

                collected[coupon - 1] = true;
                distinctCount++;

                System.out.println("Collected coupon: " + coupon);
            }
        }

        System.out.println("\nAll " + n + " distinct coupons collected.");
        System.out.println("Total random numbers generated: " + count);

        scanner.close();
    }
}