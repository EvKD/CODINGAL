import java.util.Scanner;

public class MaximumNumber {

    // Iterative function
    public static int iterativeMax(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }

    // Recursive function
    public static int recursiveMax(int[] arr, int n) {
        if (n == 1) {
            return arr[0];
        }

        int max = recursiveMax(arr, n - 1);

        if (arr[n - 1] > max) {
            return arr[n - 1];
        }

        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("FIND THE MAXIMUM NUMBER");

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter a positive number.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter the numbers:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Iterative Maximum: " + iterativeMax(arr));

        System.out.println("Recursive Maximum: " + recursiveMax(arr, n));

        sc.close();
    }
}