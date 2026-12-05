import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] nums = new int[n + 1];
        int[] prefix = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            nums[i] = sc.nextInt();
            prefix[i] = prefix[i - 1] + nums[i];
        }

        int[][] dp = new int[n + 1][n + 1];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                dp[i][j] = Integer.MAX_VALUE;
            }
        }

        dp[0][0] = 0;

        // i 사용한 원소 개수
        for (int i = 1; i <= n; i++) {
            
            // j 구간 개수
            for (int j = 1; j <= Math.min(i, m); j++) {

                // 마지막 구간의 시작 위치 탐색
                for (int k = j - 1; k < i; k++) {

                    if (dp[k][j - 1] == Integer.MAX_VALUE) {
                        continue;
                    }

                    int lastSum = prefix[i] - prefix[k];

                    int candidate = Math.max(dp[k][j - 1], lastSum);

                    dp[i][j] = Math.min(dp[i][j], candidate);
                }
            }
        }
            
        System.out.print(dp[n][m]);
        
    }
}