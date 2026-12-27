import java.util.Scanner;
public class Main {
    // 상하좌우
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    static int n, r, c;
    static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        r = sc.nextInt();
        c = sc.nextInt();
        grid = new int[n+1][n+1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int val = grid[r][c];
        int x = r;
        int y = c;

        StringBuilder sb = new StringBuilder();
        sb.append(val).append(" ");

        while(true) {
            boolean stop = true;
            for (int d = 0; d < 4; d++) {

                int nx = x + dx[d];
                int ny = y + dy[d];

                if (inRange(nx, ny) && grid[nx][ny] > val) {
                    x = nx;
                    y = ny;
                    val = grid[x][y];
                    sb.append(val).append(" ");
                    stop = false;
                    break;
                }
                             
            }

            if (stop)
                break;
        }

        System.out.print(sb);

    }

    public static boolean inRange(int x, int y) {
        return 0 < x && x <= n && 0 < y && y <= n;
    }
}