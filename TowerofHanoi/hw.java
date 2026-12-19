public class hw {

    public static void hanoi(int n, int source, int destination, int auxiliary) {

        if (n == 1) {
            System.out.println("Move disk 1 from Tower " + source
                    + " to Tower " + destination);
            return;
        }

        hanoi(n - 1, source, auxiliary, destination);

        System.out.println("Move disk " + n + " from Tower " + source
                + " to Tower " + destination);

        hanoi(n - 1, auxiliary, destination, source);
    }

    public static void main(String[] args) {

        System.out.println("TOWER OF HANOI");

        int n = 6;

        System.out.println("Number of disks: " + n);

        hanoi(n, 1, 2, 3);

    }
}