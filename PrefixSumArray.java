import java.util.Scanner;

public class PrefixSumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] prefix = new long[n];

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += sc.nextLong();
            prefix[i] = sum;
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(prefix[i]);
        }
        System.out.println();
        sc.close();
    }
}
