import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListOperations {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();

        a.add(0, 5);
        a.add(1, 10);
        a.add(2, 20);

        System.out.println("ADDING ELEMENTS");
        System.out.println(a.add(30));
        System.out.println(a);

        System.out.println("GET THE VALUE AT INDEX 2");
        System.out.println(a.get(2));

        System.out.println("REMOVING THE ELEMENT AT INDEX 1");
        System.out.println(a.remove(1));
        System.out.println(a);

        System.out.println(a.remove(Integer.valueOf(30)));
        System.out.println(a);

        System.out.println("RETAIN ALL");
        System.out.println(a.retainAll(Arrays.asList(20, 30)));
        System.out.println(a);

        System.out.println(a.addAll(Arrays.asList(30, 40, 50, 60)));
        System.out.println(a);
    }
}
