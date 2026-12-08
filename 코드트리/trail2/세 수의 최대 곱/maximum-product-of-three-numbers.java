
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        int plus = 0;
        int minus = 0;
        int zero = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            if (arr[i] > 0) plus++;
            else if (arr[i] < 0) minus++;
            else zero++;
        }

        Arrays.sort(arr);

        int ans = Integer.MIN_VALUE;

        // 양수 3개
        if (plus >= 3) {
            ans = Math.max(ans,
                    arr[n - 1] * arr[n - 2] * arr[n - 3]);
        }

        // 음수 2개 + 양수 1개
        if (minus >= 2 && plus >= 1) {
            ans = Math.max(ans,
                    arr[0] * arr[1] * arr[n - 1]);
        }

        // 양수 곱이 없는 경우 0도 고려
        if (zero > 0) {
            ans = Math.max(ans, 0);
        }

        // 양수도 0도 없는 경우
        if (ans == Integer.MIN_VALUE) {
            ans = arr[n - 1] * arr[n - 2] * arr[n - 3];
        }

        System.out.println(ans);
    }
}
