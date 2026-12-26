import java.util.Scanner;
public class Main {
    static int[][] grid;
    static int n, m;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        int[] bombCols = new int[m];
        for (int i = 0; i < m; i++)
            bombCols[i] = sc.nextInt();
        
        for (int i = 0; i < m; i++) {
            explode(bombCols[i] - 1);
            drop();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void explode(int col) {
        
        int k = 0; // 해당 열의 가장 위쪽에 있는 0이 아닌 정수 추출
        int row = 0;
        for (int r = 0; r < n; r++) {
            if (grid[r][col] != 0) {
                k = grid[r][col];
                row = r;
                break;
            }
        }

        // 터질 폭탄이 없음
        if (k == 0)
            return;

        // 터질 폭탄 범위 확인
        for (int i = row - k + 1; i < row + k; i++) {
            for (int j = col - k + 1; j < col + k; j++) {
                // 격자 내 판별
                if (!inRange(i, j))
                    continue;
                
                // 맨헤튼 커리가 k 이하인 영역 처리
                if ((i == row || j == col) && (Math.abs(row - i) + Math.abs(col - j) < k)) {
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

            // 남은 위에 영역 0 처리
            while (idx >= 0) {
                grid[idx][j] = 0;
                idx--;
            }
        }
    }
}