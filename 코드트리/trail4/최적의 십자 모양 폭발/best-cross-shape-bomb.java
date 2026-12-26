import java.util.Scanner;

public class Main {
    static int[][] origin;
    static int[][] grid;

    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        origin = new int[n][n];
        grid = new int[n][n];
        
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                origin[i][j] = sc.nextInt();
                
        int ans = 0;

        // 모든 칸을 폭탄 중심으로 완전 탐색
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                copyOriginToGrid();
                explode(r, c);
                drop();
                ans = Math.max(ans, countPairs());
            }
        }

        System.out.print(ans);
    }

    public static void copyOriginToGrid() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = origin[i][j];
            }
        }
    }

    public static void explode(int row, int col) {
        int k = grid[row][col];
        if (k == 0) return;

        for (int i = row - k + 1; i < row + k; i++) {
            for (int j = col - k + 1; j < col + k; j++) {
                if (!inRange(i, j))
                    continue;

                int dist = Math.abs(row - i) + Math.abs(col - j);
                if ((i == row || j == col) && dist < k) {
                    grid[i][j] = 0;
                }
            }
        }
    }

    public static boolean inRange(int r, int c) {
        return (0 <= r && r < n && 0 <= c && c < n);
    }

    public static void drop() {
        for (int j = 0; j < n; j++) {
            int idx = n - 1;

            for (int i = n - 1; i >= 0; i--) {
                if (grid[i][j] != 0) {
                    grid[idx][j] = grid[i][j];
                    idx--;
                }
            }

            // 남은 위쪽 영역 0 처리
            while (idx >= 0) {
                grid[idx][j] = 0;
                idx--;
            }
        }
    }

    // 상하좌우 인접 동일 정수 쌍 개수 (중복 방지를 위해 우/하만 검사)
    public static int countPairs() {
        int pairs = 0;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int cur = grid[r][c];
                if (cur == 0) continue;

                if (inRange(r, c + 1) && grid[r][c + 1] == cur)
                    pairs++;
                
                if (inRange(r + 1, c) && grid[r + 1][c] == cur)
                    pairs++;
            }
        }

        return pairs;
    }
}