import java.util.Scanner;

public class Main {

    public static int countStairPaths(int n) {

        if (n == 0) {
            return 1;
        }

        if (n < 0) {
            return 0;
        }

        int path1 = countStairPaths(n - 1);
        int path2 = countStairPaths(n - 2);
        int path3 = countStairPaths(n - 3);

        return path1 + path2 + path3;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(countStairPaths(n));

        sc.close();
    }
}
