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

        // 위쪽 테두리 -> 아래(0)
        for (int c = 0; c < n; c++) {
            ans = Math.max(ans, simulate(0, c, 0));
        }

        // 오른쪽 테두리 -> 왼쪽(1)
        for (int r = 0; r < n; r++) {
            ans = Math.max(ans, simulate(r, n - 1, 1));
        }
        // 아래쪽 테두리 -> 위(2)
        for (int c = 0; c < n; c++) {
            ans = Math.max(ans, simulate(n - 1, c, 2));
        }
        // 왼쪽 테두리 -> 오른쪽(3)
        for (int r = 0; r < n; r++) {
            ans = Math.max(ans, simulate(r, 0, 3));
        }

        System.out.println(ans);
   
    }

    private static int simulate(int x, int y, int dir) {
        int time = 1;

        while (inRange(x, y)) {
            time++;
            if (grid[x][y] != 0) {
                dir = switchDir(dir, grid[x][y]);
            }

            x += DX[dir];
            y += DY[dir];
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
            if (d == 0)
                d = 1;
            else if (d == 1)
                d = 0;
            else if (d == 2)
                d = 3;
            else
                d = 2;
        }
        // Cell (2) : '\'
        // 아래(0) -> 오른쪽(3)
        // 왼쪽(1) -> 위(2)
        // 위(2) -> 왼쪽(1)
        // 오른쪽(3) -> 아래(0)
        else {
            if (d == 0)
                d = 3;
            else if (d == 1)
                d = 2;
            else if (d == 2)
                d = 1;
            else
                d = 0;
        }

        return d;

    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}