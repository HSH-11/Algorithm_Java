import java.util.Scanner;
public class Main {
    static int n, x, y;
    static char[][] maze;
    // 우, 하, 좌, 상
    static int[] dx = {0, 1, 0, -1};
    static int[] dy = {1, 0, -1, 0};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        x = sc.nextInt() - 1;
        y = sc.nextInt() - 1;
        
        maze = new char[n][n];      
        for (int i = 0; i < n; i++) {
            String line = sc.next();
            for (int j = 0; j < n; j++) {
                maze[i][j] = line.charAt(j);
            }
        }

        boolean[][][] visited = new boolean[n][n][4];
        int T = 0;
        int dir = 0; // 우측 방향 시작

        while(true) {
            if (visited[x][y][dir]) {
                System.out.print(-1);
                return;
            }

            visited[x][y][dir] = true;

            // 이동할 위치
            int nx = x + dx[dir];
            int ny = y + dy[dir];

            // Step 1. 바라보고 방향 앞이 벽이면 반시계 90도 회전 (시간 소모 없음)
            if (inRange(nx, ny) && maze[nx][ny] == '#') {
                int rot = 0;
                while (rot < 4 && inRange(nx, ny) && maze[nx][ny] == '#') {
                    dir = (dir + 3) % 4;
                    if (visited[x][y][dir]) {
                        System.out.print(-1);
                        return;
                    }

                    visited[x][y][dir] = true;
                    nx = x + dx[dir];
                    ny = y + dy[dir];
                    rot++;
                }
            }

            // Step 2 - Case 1: 바로 앞이 격자 밖이면 이동하여 탈출
            T++;
            if (!inRange(nx, ny)) {
                System.out.print(T);
                return;
            }

            // 이동한 위치 기준 오른쪽 칸 확인
            int rdir = (dir + 1) % 4;
            int rx = nx + dx[rdir];
            int ry = ny + dy[rdir];


            // Case 2. 오른쪽에 짚을 벽이 있으면 그 방향으로 한 칸 이동
            if (inRange(rx, ry) && maze[rx][ry] == '#') {
                x = nx;
                y = ny;
            }
            // Case 3. 오른쪽에 벽이 없으면 이동 후 시계 90도 회전해 한 칸 더 전진
            else {
                x = nx;
                y = ny;
                dir = rdir;

                T++;
                int tx = x + dx[dir];
                int ty = y + dy[dir];
                if (!inRange(tx, ty)) {
                    System.out.print(T);
                    return;
                }

                x = tx;
                y = ty;
            }
        }        
    }

    public static boolean inRange(int r, int c) {
        return 0 <= r && r < n && 0 <= c && c < n;
    }
}