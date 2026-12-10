import java.util.Scanner;

public class SumOfFirstK {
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
        if (k < 0 || k > n) {
            System.out.println("Invalid K");
        } else if (k == 0) {
            System.out.println(0);
        } else {
            System.out.println(prefix[k - 1]);
        }
        sc.close();
    }
}
