import java.util.Arrays;
import java.util.Vector;

public class VectorExample {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();

        a.add(5);
        a.add(1, 6);
        a.addAll(Arrays.asList(7, 8, 9, 4));
        System.out.println("ADD : " + a);

        a.clear();
        System.out.println("REMOVED : " + a);

        a.addElement(2);
        System.out.println("ADD : " + a);

        // addFirst() and addLast() require Java 21 or later.
        a.addFirst(5);
        System.out.println("ADD FIRST : " + a);

        a.addLast(9);
        System.out.println("ADD LAST : " + a);
    }
}
