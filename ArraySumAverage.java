public class ArraySumAverage {
    public static void main(String[] args) {
        int[] arr = {4, 7, 2, 9, 6};
        int n = arr.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
        }

        double avg = (double) sum / n;

        System.out.println(avg);
        System.out.print(sum);
    }
}
