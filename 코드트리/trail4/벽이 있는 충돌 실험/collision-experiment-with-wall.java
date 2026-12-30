import java.util.Scanner;
public class Main {
    static int N, M;
    // 0: D, 1: L, 2: U, 3: R
    static final int[] DX = {1, 0, -1, 0};
    static final int[] DY = {0, -1, 0, 1};

    static int[][] grid;
    static int[][] nextGrid;
    static int[][] dir;
    static int[][] nextDir;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt(); // 테스트케이스 수
        while(T-- > 0) {
            N = sc.nextInt();
            M = sc.nextInt();

            grid = new int[N][N];
            dir = new int[N][N];

            for (int i = 0; i < M; i++) {
                int x = sc.nextInt() - 1;
                int y = sc.nextInt() - 1;
                int d = toDir(sc.next().charAt(0));

                // 구슬 위치 및 방향 초기화
                grid[x][y] = 1;
                dir[x][y] = d;
            }

            // 언제까지 게임을 진행해야하는가? 충분한 시간?
            for (int i = 0; i < N * 2; i++) {
                // 구슬 이동
                moveAll();         
                // 충돌 확인
                removeDuplicateMarbles();
            }
            
            // 최종 구슬 개수 출력
            int marbles = 0;
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    marbles += grid[i][j];
                }
            }

            System.out.println(marbles);
        }
    }

    private static void moveAll() {
        nextGrid = new int[N][N];
        nextDir = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (grid[i][j] == 0)
                    continue;

                int d = dir[i][j];
                // 방향에 따른 이동
                int nx = i + DX[d];
                int ny = j + DY[d];

                // 벽에 부딪히게 되면 방향만 반대로 뒤집기
                if (!inRange(nx, ny)) {
                    nextGrid[i][j]++;
                    nextDir[i][j] = switchDir(d);
                }
                else {
                    nextGrid[nx][ny]++;
                    nextDir[nx][ny] = d; // 방향 유지
                }                
            }
        }
    }

    private static void removeDuplicateMarbles() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (nextGrid[i][j] > 1) {
                    nextGrid[i][j] = 0;
                    nextDir[i][j] = 0;
                }
            }
        }

        grid = nextGrid;
        dir = nextDir;

    }

    private static int switchDir(int d) {
        // D , U
        if (d == 0 || d == 2) {
            if (d == 0)
                return 2;
            return 0;
        }
        // L, R
        else {
            if (d == 1)
                return 3;
            return 1;
        }
    }

    private static int toDir(char d) {
        switch (d) {
            case 'D' :
                return 0;
            case 'L' : 
                return 1;
            case 'U' :
                return 2;
            case 'R' :
                return 3;
            default:
                throw new IllegalArgumentException("Unknown direction: " + d);
        }
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < N && 0 <= y && y < N;
    }
}