import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = sc.nextInt();
        int[] arr = new int[n];

        int ans = Integer.MAX_VALUE;
        int T = 0; // 43

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            T += arr[i];
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int sum = T - (arr[i] + arr[j]);
                ans = Math.min(ans, Math.abs(s - sum));

            }
        }

        System.out.print(ans);
        
    }
}