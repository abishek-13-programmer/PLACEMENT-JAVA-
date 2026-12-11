import java.util.ArrayList;

public class ArrayListStringExample {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();

        a.add(0, "python");
        a.add(1, "java");
        a.add(2, "c++");

        System.out.println("ADDING ELEMENTS");
        System.out.println(a.add("c"));
        System.out.println(a);

        System.out.println("GET THE VALUE OF INDEX");
        System.out.println(a.get(2));

        System.out.println("REMOVING THE ELEMENT AT INDEX 1");
        System.out.println(a.remove(1));

        System.out.println("ELEMENTS AFTER REMOVAL");
        System.out.println(a);

        System.out.println(a.remove(String.valueOf("java")));
        System.out.println(a);
    }
}
