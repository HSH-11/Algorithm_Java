
import java.util.Scanner;

public class Main {

    static int n, m;
    static int[][] grid;
    static long[][] prefix;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        grid = new int[n][m];
        prefix = new long[n + 1][m + 1];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        // 2차원 누적합 생성
        makePrefixSum();

        long ans = Long.MIN_VALUE;

        // 첫 번째 직사각형
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int k = i; k < n; k++) {
                    for (int l = j; l < m; l++) {

                        // 두 번째 직사각형
                        for (int a = 0; a < n; a++) {
                            for (int b = 0; b < m; b++) {
                                for (int c = a; c < n; c++) {
                                    for (int d = b; d < m; d++) {

                                        // 겹치는 경우 제외
                                        if (isOverlapped(
                                            i, j, k, l,
                                            a, b, c, d
                                        )) {
                                            continue;
                                        }

                                        // 두 직사각형의 합
                                        long sum1 = rectSum(i, j, k, l);
                                        long sum2 = rectSum(a, b, c, d);

                                        ans = Math.max(ans, sum1 + sum2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        System.out.println(ans);
    }

    // 2차원 누적합 생성
    public static void makePrefixSum() {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                prefix[i][j] =
                    grid[i - 1][j - 1]
                    + prefix[i - 1][j]
                    + prefix[i][j - 1]
                    - prefix[i - 1][j - 1];
            }
        }
    }

    // 직사각형 내부 합 O(1)
    public static long rectSum(int x1, int y1, int x2, int y2) {
        return prefix[x2 + 1][y2 + 1]
             - prefix[x1][y2 + 1]
             - prefix[x2 + 1][y1]
             + prefix[x1][y1];
    }

    // 두 직사각형이 겹치는지 확인 O(1)
    public static boolean isOverlapped(
        int r1, int c1, int r2, int c2,
        int r3, int c3, int r4, int c4
    ) {
        if (r2 < r3 || r4 < r1 ||
            c2 < c3 || c4 < c1) {
            return false;
        }

        return true;
    }
}
