import java.util.Scanner;
public class Main {
    static int n;
    static int[][] grid;
    static int[][] count;
    static int[][] nextCount;
    static int[] dx = {-1, 1, 0, 0};
    static int[] dy = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();
        int t = sc.nextInt();

        grid = new int[n][n];
        count = new int[n][n];
        

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        // 모든 구슬의 시작 위치는 서로 다름
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt() - 1;
            int y = sc.nextInt() - 1;
            count[x][y] = 1;
        }

        while (t-- > 0) {
            // 1. Next Count 값 초기화
            nextCount = new int[n][n];

            // 2. 구슬을 이동 시켜 그 다음 위치에 1 증가
            moveAll();

            // 3. Next Count의 2이상 값들은 모두 0으로 변경
            removeDuplicateMarbles();

        }


        int ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++ ) {
                    ans += count[i][j];
            }
        }

        System.out.print(ans);
        
    }

    private static void moveAll() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (count[i][j] == 0)
                    continue;
                
                int max = 0;
                int maxX = -1;
                int maxY = -1;
                for (int d = 0; d < 4; d++) {
                    int nx = i + dx[d];
                    int ny = j + dy[d];

                    if (!inRange(nx, ny))
                        continue;
                    
                    if (grid[nx][ny] > max) {
                        max = grid[nx][ny];
                        maxX = nx;
                        maxY = ny;
                    }
                }

                nextCount[maxX][maxY]++;
            }
        }
    }
    
    private static void removeDuplicateMarbles() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++ ) {
                if (nextCount[i][j] > 1)
                    nextCount[i][j] = 0;
            }
        }

        count = nextCount;
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}