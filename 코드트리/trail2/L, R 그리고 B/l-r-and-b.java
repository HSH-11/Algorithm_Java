import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.Scanner;
public class Main {

    static final int N = 10;

    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] board = new char[N][N];
        int startX = 0, startY = 0;
        int endX = 0, endY = 0;

        for (int i = 0; i < N; i++) {
            String str = sc.next();

            for (int j = 0; j < N; j++) {
                board[i][j] = str.charAt(j);

                if (board[i][j] == 'L') {
                    startX = i;
                    startY = j;
                } else if (board[i][j] == 'B') {
                    endX = i;
                    endY = j;
                }
            }
        }

        int[][] dist = new int[N][N];

        for (int i = 0; i < N; i++) {
            Arrays.fill(dist[i], -1);
        }

        Queue<int[]> q = new ArrayDeque<>();

        q.add(new int[] {startX, startY});
        dist[startX][startY] = 0;

        while (!q.isEmpty()) {
            int[] cur = q.poll();

            int x = cur[0];
            int y = cur[1];

            for (int d = 0; d < 4; d++) {
                int nx = x + dx[d];
                int ny = y + dy[d];

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;

                if (board[nx][ny] == 'R' || dist[nx][ny] != -1) continue;

                dist[nx][ny] = dist[x][y] + 1;
                q.add(new int[]{nx, ny});
            }
        }

        System.out.print(dist[endX][endY] - 1);

    }
}