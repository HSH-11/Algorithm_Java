import java.util.Scanner;
public class Main {
    // 0: D, 1: L, 2: U, 3: R
    private static final int[] DX = {1, 0, -1, 0};
    private static final int[] DY = {0, -1, 0, 1};

    static int n;
    static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, simulate(0, i, 0));         // 위 -> 아래
            ans = Math.max(ans, simulate(i, n - 1, 1));     // 오른쪽 -> 왼쪽
            ans = Math.max(ans, simulate(n - 1, i, 2));     // 아래 -> 위
            ans = Math.max(ans, simulate(i, 0, 3));         // 왼쪽 -> 오른쪽
        }

        System.out.println(ans);
   
    }

    private static int simulate(int x, int y, int dir) {
        int time = 1;

        while (inRange(x, y)) {
            if (grid[x][y] != 0) {
                dir = switchDir(dir, grid[x][y]);
            }

            x += DX[dir];
            y += DY[dir];
            time++;
        }

        return time;
    }


    private static int switchDir (int d, int cell) {

        // Cell (1) : '/'
        // 아래(0) -> 왼(1)
        // 왼쪽(1) -> 아래(0)
        // 위(2) -> 오른쪽(3)
        // 오른쪽(3) -> 위(2)
        if (cell == 1) {
            return d ^ 1;
        }
        // Cell (2) : '\'
        // 아래(0) -> 오른쪽(3)
        // 왼쪽(1) -> 위(2)
        // 위(2) -> 왼쪽(1)
        // 오른쪽(3) -> 아래(0)
        if (cell == 2) {
            return 3 - d;
        }

        throw new IllegalArgumentException("Unknown cell type: " + cell);
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}