import java.util.Scanner;
public class Main {
    static int n;
    static int[][] grid;
    // 시계 방향
    static int[] dx = {-1, -1, 0, 1, 1, 1, 0, -1};
    static int[] dy = {0, 1, 1, 1, 0, -1, -1, -1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();
        grid = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        for (int k = 0; k < m; k++) {
            for (int target = 1; target <= n * n; target++) {
                simulate(target);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
     }

    private static void simulate (int num) {

        // num의 위치 찾고 스위치하고 종료
        // 만약 스위치하고 종료하지 않으면 위치가 갱신된 타겟 넘버를 다시 스위치하는 문제 발생
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] != num)
                    continue;
            
                int max = 0;
                int maxX = -1;
                int maxY = -1;

                // 인접한 수들 중 가장 큰 값 위치 찾기
                for (int d = 0; d < 8; d++) {
                    int nx = i + dx[d];
                    int ny = j + dy[d];

                    if (!inRange(nx, ny))
                        continue;
                        
                    if (grid[nx][ny] > max) {
                        maxX = nx;
                        maxY = ny;
                        max = grid[nx][ny];
                    }
                     
                }

                // 가장 큰 값과 위치 바꾸기
                if (maxX != -1) {
                    int temp = grid[i][j];
                    grid[i][j] = grid[maxX][maxY];
                    grid[maxX][maxY] = temp;
                }

                return;                  
            }
        }
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}