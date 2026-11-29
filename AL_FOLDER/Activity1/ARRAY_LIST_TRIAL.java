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