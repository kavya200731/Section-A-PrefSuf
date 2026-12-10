import java.util.Scanner;

public class SuffixSumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] array = new long[n];
        long[] suffix = new long[n];

        for (int i = 0; i < n; i++) {
            array[i] = sc.nextLong();
        }

        long sum = 0;
        for (int i = n - 1; i >= 0; i--) {
            sum += array[i];
            suffix[i] = sum;
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(suffix[i]);
        }
        System.out.println();
        sc.close();
    }
}
