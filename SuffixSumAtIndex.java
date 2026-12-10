import java.util.Scanner;

public class SuffixSumAtIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] array = new long[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextLong();
        }

        int k = sc.nextInt();
        if (k < 0 || k >= n) {
            System.out.println("Invalid index");
        } else {
            long sum = 0;
            for (int i = k; i < n; i++) {
                sum += array[i];
            }
            System.out.println(sum);
        }
        sc.close();
    }
}
