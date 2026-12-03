
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Q1. Simple Interest and Total Repayment
        int p = sc.nextInt();
        int r = sc.nextInt();
        int t = sc.nextInt();

        double si = (p * r * t) / 100.0;
        double total = p + si;

        System.out.println("Simple Interest: " + si);
        System.out.println("Total Repayment: " + total);


        // Q2. Character Identification
        char ch = sc.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Uppercase Letter");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println("Lowercase Letter");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println("Digit");
        } else {
            System.out.println("Special Character");
        }


        // Q3. Product of Digits
        int n = sc.nextInt();
        int product = 1;

        while (n > 0) {
            int digit = n % 10;
            product = product * digit;
            n = n / 10;
        }

        System.out.println("Product of Digits: " + product);


        // Q4. Fibonacci Series
        int terms = sc.nextInt();

        int a = 0, b = 1;

        for (int i = 1; i <= terms; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }

        System.out.println();


        // Q5. Count Positive, Negative and Zero
        int size = sc.nextInt();

        int[] arr = new int[size];

        int positive = 0, negative = 0, zero = 0;

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] > 0) {
                positive++;
            } else if (arr[i] < 0) {
                negative++;
            } else {
                zero++;
            }
        }

        System.out.println("Positive: " + positive);
        System.out.println("Negative: " + negative);
        System.out.println("Zero: " + zero);


        // Q6. ATM PIN Verification System
        int correctPin = 1234;
        int attempts = 3;
        boolean granted = false;

        while (attempts > 0) {
            System.out.println("Enter PIN:");
            int pin = sc.nextInt();

            if (pin == correctPin) {
                System.out.println("Access Granted");
                granted = true;
                break;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("Remaining Attempts: " + attempts);
                }
            }
        }

        if (!granted) {
            System.out.println("Account Temporarily Locked");
        }


        // Q7. Missing Number in an Array
        int n1 = sc.nextInt();

        int[] arr1 = new int[n1 - 1];

        int sum = 0;

        for (int i = 0; i < n1 - 1; i++) {
            arr1[i] = sc.nextInt();
            sum = sum + arr1[i];
        }

        int expectedSum = n1 * (n1 + 1) / 2;

        int missing = expectedSum - sum;

        System.out.println("Missing Number: " + missing);

        sc.close();
    }
}
