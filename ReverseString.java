public class ReverseString {
    public static void main(String[] args) {
        char[] s = "hello".toCharArray();

        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left = left + 1;
            right = right - 1;
        }

        System.out.println(new String(s));
    }
}
