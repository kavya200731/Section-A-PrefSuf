import java.util.Scanner;

public class UpdatePrefixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] array = new long[n];
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextLong();
        }

        int index = sc.nextInt();
        long value = sc.nextLong();
        if (index < 0 || index >= n) {
            System.out.println("Invalid index");
            sc.close();
            return;
        }
        array[index] = value;

        long[] prefix = new long[n];
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += array[i];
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
