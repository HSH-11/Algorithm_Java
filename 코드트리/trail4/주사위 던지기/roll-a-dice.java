import java.util.Scanner;

public class Main {
    // 0: R(우), 1: D(하), 2: L(좌), 3: U(상)
    private static final int[] DR = {0, 1, 0, -1};
    private static final int[] DC = {1, 0, -1, 0};

    private static int n;
    private static int U = 1, F = 2, R = 3;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();
        int r = sc.nextInt() - 1;
        int c = sc.nextInt() - 1;

        int[][] grid = new int[n][n];
        grid[r][c] = bottomValue();

        for (int i = 0; i < m; i++) {
            int dir = toDirIndex(sc.next());
            int nr = r + DR[dir];
            int nc = c + DC[dir];

            if (!inRange(nr, nc)) {
                continue;
            }

            r = nr;
            c = nc;
            roll(dir);
            grid[r][c] = bottomValue();
        }

        int sum = 0;
        for (int[] row : grid) {
            for (int val : row) {
                sum += val;
            }
        }
        System.out.print(sum);
    }

    private static int toDirIndex(String cmd) {
        switch (cmd) {
            case "R":
                return 0;
            case "D":
                return 1;
            case "L":
                return 2;
            case "U":
                return 3;
            default:
                throw new IllegalArgumentException("Unknown direction: " + cmd);
        }
    }

    private static int bottomValue() {
        return 7 - U;
    }

    private static void roll(int dir) {
        int nextU, nextF, nextR;
        switch (dir) {
            case 0: // R: 위 <- 왼(7-R), 앞 고정, 오른 <- 위
                nextU = 7 - R;
                nextF = F;
                nextR = U;
                break;
            case 1: // D: 위 <- 뒤(7-F), 앞 <- 위, 오른 고정
                nextU = 7 - F;
                nextF = U;
                nextR = R;
                break;
            case 2: // L: 위 <- 오른, 앞 고정, 오른 <- 아래(7-U)
                nextU = R;
                nextF = F;
                nextR = 7 - U;
                break;
            case 3: // U: 위 <- 앞, 앞 <- 아래(7-U), 오른 고정
                nextU = F;
                nextF = 7 - U;
                nextR = R;
                break;
            default:
                throw new IllegalArgumentException("Invalid direction: " + dir);
        }
        U = nextU;
        F = nextF;
        R = nextR;
    }

    private static boolean inRange(int r, int c) {
        return 0 <= r && r < n && 0 <= c && c < n;
    }
}