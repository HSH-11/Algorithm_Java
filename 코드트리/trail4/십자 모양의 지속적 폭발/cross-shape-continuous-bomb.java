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
        
        for (int i = 0; i < m; i++) {
            int col = sc.nextInt() - 1;

            int row = getBombRow(col);

            if (row == -1)
                continue;
            
            explode(row, col);
            drop();
        }

        printGrid();
    }

    // 해당 열의 가장 위쪽에 있는 폭탄 위치 탐색
    public static int getBombRow(int col) {
        for (int row = 0; row < n; row++) {
            if (grid[row][col] != 0)
                return row;
        }

        return -1;
    }

    public static void explode(int row, int col) {
        
        int k = grid[row][col];

        for (int i = row - k + 1; i < row + k; i++) {
            for (int j = col - k + 1; j < col + k; j++) {

                if (!inRange(i, j))
                    continue;
                
                int dist = Math.abs(row - i) + Math.abs(col - j);

                if ((i == row || j == col ) && dist < k)
                    grid[i][j] = 0;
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

    public static void printGrid() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }
}