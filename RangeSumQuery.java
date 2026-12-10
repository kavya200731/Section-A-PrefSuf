import java.util.Scanner;

public class RangeSumQuery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] prefix = new long[n];

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += sc.nextLong();
            prefix[i] = sum;
        }

        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int left = sc.nextInt();
            int right = sc.nextInt();
            if (left < 0 || right >= n || left > right) {
                System.out.println("Invalid range");
            } else {
                long result = prefix[right] - (left == 0 ? 0 : prefix[left - 1]);
                System.out.println(result);
            }
        }
        sc.close();
    }
}
