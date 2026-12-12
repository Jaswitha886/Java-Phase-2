
public class Main {

    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10, 12};
        int k = 3;
        int max = 0;
        for (int i = 0; i <= arr.length - k; i++) {
            int sum = 0;
            for (int j = i; j < i + k; j++) {
                sum = sum + arr[j];
            }
            if (sum > max) {
                max = sum;
            }
        }
        System.out.println(max);
    }
}
