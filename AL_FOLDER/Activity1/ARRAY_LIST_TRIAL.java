import java.util.*;

class ARRAY_LIST_TRIAL {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the number of arrays you want to input: ");
        int n = scn.nextInt();

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter the size of the array " + (i + 1) + ": ");
            int n1 = scn.nextInt();

            ArrayList<Integer> l2 = new ArrayList<>();
            System.out.println("Enter the " + n1 + " integers for array " + (i + 1) + ": ");

            for (int j = 0; j < n1; j++) {
                l2.add(scn.nextInt());
            }

            list.add(l2);
        }

        System.out.print("Enter the numbers of queries to process: ");
        int num = scn.nextInt();

        for (int k = 0; k < num; k++) {
            System.out.print("Enter row and column for query " + (k + 1) + ": ");
            int E = scn.nextInt();
            int V = scn.nextInt();

            try {
                System.out.println("The Element at (" + E + " " + V + "): "
                        + list.get(E - 1).get(V - 1));
            } catch (IndexOutOfBoundsException e) {
                System.out.println("ERROR!");
            }
        }

        scn.close();
    }
}















































import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double num1, num2;

        System.out.println("===== MY CALCULATOR =====");

        // Input two numbers
        System.out.print("Enter the first number: ");
        num1 = input.nextDouble();

        System.out.print("Enter the second number: ");
        num2 = input.nextDouble();

        // Perform the four operations
        System.out.println("\n===== RESULTS =====");

        System.out.println("Addition: " + (num1 + num2));

        System.out.println("Subtraction: " + (num1 - num2));

        System.out.println("Multiplication: " + (num1 * num2));

        if (num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
        } else {
            System.out.println("Division: Cannot divide by zero!");
        }

        input.close();
    }
}
