import java.util.ArrayList;

public class SWAP {

    public static ArrayList<String> swapFirstLast(ArrayList<String> list) {
        if (list.size() > 1) {
            String temp = list.get(0);
            list.set(0, list.get(list.size() - 1));
            list.set(list.size() - 1, temp);
        }
        return list;
    }

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("hello");
        list.add("world");

        ArrayList<String> result = swapFirstLast(list);

        System.out.println(result);
    }
}