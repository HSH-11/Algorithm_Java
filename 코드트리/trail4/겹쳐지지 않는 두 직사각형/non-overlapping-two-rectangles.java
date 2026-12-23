import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] grid = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int ans = Integer.MIN_VALUE;
        
        // 첫 번째 직사각형 시작 위치
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                // 두 번째 직사각형 시작 위치
                for (int k = 0; k < n; k++) { 
                    for (int l = 0; l < m; l++) {

                        // 첫 번째 직사각형의 높이와 너비
                        for (int h1 = 1; h1 <= n; h1++) {
                            for (int w1 = 1; w1 <= m; w1++) {

                                // 첫 번째 사각형의 좌표
                                int r1 = i;
                                int c1 = j;
                                int r2 = i + h1 - 1;
                                int c2 = j + w1 - 1;

                                // 범위 검사
                                if (r2 >= n || c2 >= m)
                                    continue;
                           
                                // 두 번째 직사각형의 높이와 너비 
                                for (int h2 = 1; h2 <= n; h2++) {
                                    for (int w2 = 1; w2 <= m; w2++) {
                                        
                                        // 두 번째 직사각형 좌표
                                        int r3 = k;
                                        int c3 = l;
                                        int r4 = k + h2 - 1;
                                        int c4 = l + w2 - 1;

                                        // 범위 검사
                                        if (r4 >= n || c4 >= m)
                                            continue;

                                        // 두 직사각형이 겹치면 제외
                                        if (isOverlapped(
                                            r1, c1, r2, c2,
                                            r3, c3, r4, c4
                                        )) {
                                            continue;
                                        }

                                        // 첫 번째 직사각형의 합
                                        int sum = 0;

                                        for (int x = r1; x <= r2; x++) {
                                            for (int y = c1; y <= c2; y++) {
                                                sum += grid[x][y];
                                            }
                                        }

                                        // 두 번째 직사각형의 합
                                        for (int x = r3; x <= r4; x++) {
                                            for (int y = c3; y <= c4; y++) {
                                                sum += grid[x][y];
                                            }
                                        }

                                        ans = Math.max(ans, sum);

                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        
        System.out.print(ans);

    }

    
    public static boolean isOverlapped(
        int r1, int c1, int r2, int c2,
        int r3, int c3, int r4, int c4
    ) {
        // 겹치지 않는 경우
        if (r2 < r3 || r4 < r1 ||
            c2 < c3 || c4 < c1) {
            return false;
        }

        return true;
    }
}