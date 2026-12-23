import java.util.Scanner;
public class Main {

    static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        grid = new int[n][m];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        int ans = 0;
        
        // 좌상단, 우하단 좌표 설정
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int k = i; k < n; k++) {
                    for (int l = j; l < m; l++) {
                        
                        // 영역 안의 정수들이 전부 양수인지 판별
                        if (!isPositive(i, j, k, l))
                            continue;
              
                        ans = Math.max(ans, (k - i + 1) * (l - j + 1));

                    }
                }
            }
        }

        if (ans == 0)
            System.out.print("-1");
        else
            System.out.print(ans);
    }

    public static boolean isPositive (int r1, int c1, int r2, int c2) {
        for (int i = r1; i <= r2; i++) {
            for (int j = c1; j <= c2; j++) {
                if (grid[i][j] <= 0)
                    return false;
            }
        }
        return true;
    }
}