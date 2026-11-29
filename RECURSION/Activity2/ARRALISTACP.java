import java.util.ArrayList;
import java.util.Scanner;

public class ARRALISTACP {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            list.add(sc.nextInt());
        }

        int Q = sc.nextInt();

        if (Q == 1) {
            int p = sc.nextInt();
            int r = sc.nextInt();

            list.add(p, r);

            for (int num : list) {
                System.out.print(num + " ");
            }
        }

        else if (Q == 2) {
            int p = sc.nextInt();

            int lastIndex = -1;

            for (int i = list.size() - 1; i >= 0; i--) {
                if (list.get(i) == p) {
                    lastIndex = i;
                    break;
                }
            }

            System.out.println(lastIndex);
        }

        sc.close();
    }
}