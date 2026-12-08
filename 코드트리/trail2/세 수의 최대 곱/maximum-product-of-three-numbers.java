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
            if (arr[i] > 0) 
                plus++;
            else if (arr[i] < 0)
                minus++;
            else
                zero++;
        }

        Arrays.sort(arr);
        
        int ans = Integer.MIN_VALUE;

        // 양수 3개
        if (plus >= 3) {
            ans = Math.max(ans, arr[n-1] * arr[n-2] * arr[n-3]);
        }
        // 음수 2 양수 1
        if (minus >= 2 && plus >= 1) {
            ans = Math.max(ans, arr[0] * arr[1] * arr[n-1]);
        }
        // 음수 1 양수 2
        if (minus >= 1 && plus >= 2) {
            ans = Math.max(ans, arr[0] * arr[n-1] * arr[n-2]);
        }
        // 음수 3
        if (minus >= 3) {
            ans = Math.max(ans, arr[minus - 3] * arr[minus - 2] * arr[minus - 1]);
        }

        if (ans < 0 && zero > 0)
            ans = Math.max(ans, 0);

        System.out.print(ans);
    }
}