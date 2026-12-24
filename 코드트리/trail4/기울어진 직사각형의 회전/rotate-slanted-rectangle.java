import java.util.Scanner;
public class Main {

    static int[][] grid;
    static int n;

    static final int Clockwise = 1;
    static final int CounterClockwise = 0;

    // 1번 → 2번 → 3번 → 4번 방향
    static int[] dx = {-1, -1, 1, 1};
    static int[] dy = {1, -1, -1, 1};


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++)
            for (int j = 1; j <= n; j++)
                grid[i][j] = sc.nextInt();
     
        int r = sc.nextInt();
        int c = sc.nextInt();

        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();

        int dir = sc.nextInt(); // 0 : 반시계 1 : 시계

        rotate(r, c, m1, m2, m3, m4, dir);

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void rotate(int r, int c, int m1, int m2, int m3, int m4, int dir) {
        int[] dist = {m1, m2, m3, m4};

        int len = m1 + m2 + m3 + m4;

        // 회전할 테두리 값 저장
        int[] temp = new int[len];

        // 테두리 좌표 저장
        int[] rows = new int[len];
        int[] cols = new int[len];

        int x = r;
        int y = c;
        int idx = 0;

        // 테두리 반시계 방향 순회 및 저장
        for (int d = 0; d < 4; d++) {
            for (int i = 0; i < dist[d]; i++) {

                rows[idx] = x;
                cols[idx] = y;
                temp[idx] = grid[x][y];

                idx++;

                x += dx[d];
                y += dy[d];
            }
        }

        // 회전 방향에 따라 값 이동
        for (int i = 0; i < len; i++) {

            int nextIdx;

            if (dir == Clockwise) {
                nextIdx = (i + 1) % len;
            }
            else {
                nextIdx = (i - 1 + len) % len;
            }

            grid[rows[i]][cols[i]] = temp[nextIdx];
        }
    }
    
}