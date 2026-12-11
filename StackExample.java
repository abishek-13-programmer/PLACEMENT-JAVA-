import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();

        a.push(5);
        a.push(7);
        a.push(3);
        a.push(6);

        a.pop();
        a.empty();

        System.out.println(a);
        System.out.println("EMPTY CHECK : " + a.empty());
        System.out.println("SEARCH : " + a.search(3));
        System.out.println("SIZE : " + a.size());
        System.out.println("CONTAINS : " + a.contains(7));

        System.out.println(a);
        a.clear();
        System.out.println("CLEAR : " + a);
    }
}
