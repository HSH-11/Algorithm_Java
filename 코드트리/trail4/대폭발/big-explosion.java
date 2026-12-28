import java.util.Scanner;

public class Main {
    static int n, m, r, c;
    static int[][] grid;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        r = sc.nextInt() - 1;
        c = sc.nextInt() - 1;

        grid = new int[n][n];
        grid[r][c] = 1;

        for (int t = 1; t <= m; t++) {
            int dist = (int) Math.pow(2, t - 1);

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == 0 || grid[i][j] > t)
                        continue;
                    
                    for (int d = 0; d < 4; d++) {
                        int nx = i + dx[d] * dist;
                        int ny = j + dy[d] * dist;

                        if (!inRange(nx, ny))
                            continue;
                        
                        if (grid[nx][ny] == 0)
                            grid[nx][ny] = t + 1;
                    }
                }
            }
        }

        int bombs = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] != 0)
                    bombs++;
            }
        }

        System.out.print(bombs);

    }

    public static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}