import java.util.ArrayList;

public class ArrayListBasic {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();

        a.add(20);
        a.add(30);

        System.out.println(a.add(40));
        System.out.println(a);
    }
}
