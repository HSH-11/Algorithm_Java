import java.util.Scanner;
public class Main {
    static int n, k;
    static int[] arr;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int ans = Integer.MAX_VALUE;

        for (int a = 1; a <= 100; a++) {
            if (isPossible(a)) {
                ans = Math.min(ans, a);
            }
        }

        System.out.print(ans);
    }

    public static boolean isPossible(int maxVal) {
        if (arr[0] > maxVal || arr[n - 1] > maxVal) {
            return false;
        }

        int cur = 0;

        while (cur < n - 1) {
            int next = -1;

            for (int i = cur + 1; i <= Math.min(cur + k, n - 1); i++) {
                if (arr[i] <= maxVal) {
                    next = i;
                }
            }

            if (next == -1) {
                return false;
            }

            cur = next;
        }

        return true;
    }
}