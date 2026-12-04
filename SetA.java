
public class SetA {

    public static void main(String[] args) {

        // Q1 - Number Classification
        int n = -5;

        if (n > 0) {
            System.out.println("Positive");
        } else if (n < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }


        // Q2 - Count Digits
        int num = 58392;
        int count = 0;

        while (num != 0) {
            num = num / 10;
            count++;
        }

        System.out.println("Number of digits: " + count);


        // Q3 - Loop Tracing
        int x = 1;

        for (int i = 1; i <= 5; i++) {
            x = x * 2;
        }

        System.out.println("Q3 Output: " + x);


        // Q4 - Largest Among Three Numbers
        int a = 10, b = 25, c = 15;

        if (a > b && a > c) {
            System.out.println("Largest: " + a);
        } else if (b > c) {
            System.out.println("Largest: " + b);
        } else {
            System.out.println("Largest: " + c);
        }


        // Q5 - Pattern
        int size = 4;

        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }


        // Q6 - Second Largest Distinct Element
        int arr[] = {12, 35, 1, 10, 34, 35};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            } else if (arr[i] != largest && arr[i] > second) {
                second = arr[i];
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("Second largest does not exist");
        } else {
            System.out.println("Second Largest: " + second);
        }


        // Q7 - Frequency of Elements
        int arr2[] = {2, 3, 2, 5, 3, 2, 5, 7};

        for (int i = 0; i < arr2.length; i++) {

            boolean found = false;

            for (int k = 0; k < i; k++) {
                if (arr2[i] == arr2[k]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                continue;
            }

            int freq = 0;

            for (int j = 0; j < arr2.length; j++) {
                if (arr2[i] == arr2[j]) {
                    freq++;
                }
            }

            System.out.println(arr2[i] + " appears " + freq + " times");
        }


        // Q8 - Pair Target Problem
        int arr3[] = {2, 7, 4, 5, 3, 8, 1};
        int target = 9;

        for (int i = 0; i < arr3.length; i++) {

            for (int j = i + 1; j < arr3.length; j++) {

                if (arr3[i] + arr3[j] == target) {
                    System.out.println("(" + arr3[i] + ", " + arr3[j] + ")");
                }
            }
        }
    }
}
