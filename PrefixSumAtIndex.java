import java.util.Scanner;

public class PrefixSumAtIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] prefix = new long[n];

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += sc.nextLong();
            prefix[i] = sum;
        }

        int k = sc.nextInt();
        if (k < 0 || k >= n) {
            System.out.println("Invalid index");
        } else {
            System.out.println(prefix[k]);
        }
        sc.close();
    }
}
