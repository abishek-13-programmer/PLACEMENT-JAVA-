import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        a.add(5);
        a.add(15);
        a.add(10);

        HashSet<Integer> b = new HashSet<>();
        b.add(10);
        b.add(20);
        b.add(30);
        b.add(40);

        System.out.println(a);
        System.out.println(b);

        a.add(null);
        System.out.println(a);
    }
}
