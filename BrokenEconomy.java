import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of denominations: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter denominations in ascending order:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter denomination to search: ");
        int d = sc.nextInt();

        int floor = -1;
        int ceil = -1;

        for (int i = 0; i < n; i++) {
            if (a[i] <= d) {
                floor = a[i];
            }

            if (a[i] >= d) {
                ceil = a[i];
                break;
            }
        }

        System.out.println("Floor: " + floor);
        System.out.println("Ceiling: " + ceil);

        sc.close();
    }
}