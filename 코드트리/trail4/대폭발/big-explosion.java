import java.util.Scanner;

public class Main {
    static int n, m, r, c;
    static final int DIR_NUM = 4;
    static int[][] grid;
    static int[][] nextGrid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        r = sc.nextInt() - 1;
        c = sc.nextInt() - 1;

        grid = new int[n][n];
        grid[r][c] = 1;

        int dist = 1;
        while(m-- > 0) {
            simulate(dist);
            dist *= 2;
        }

        int bombs = 0;
        for (int i = 0; i < n; i++) 
            for (int j = 0; j < n; j++) 
                bombs += grid[i][j];
            
        System.out.print(bombs);

    }

    public static void expand(int x, int y, int dist) {
        int[] dx = new int[]{-1, 1, 0, 0};
        int[] dy = new int[]{0, 0, -1, 1};
        for(int i = 0; i < 4; i++) {
            int nx = x + dx[i] * dist, ny = y + dy[i] * dist;
            if(inRange(nx, ny))
                nextGrid[nx][ny] = 1;
        }
    }

    public static void simulate(int dist) {
        // Step1. nextGrid 값을 0으로 초기화
        nextGrid = new int[n][n];

        // Step2. 폭탄을 던지는 시뮬레이션을 진행
        for(int i = 0; i < n; i++)
            for(int j = 0; j < n; j++)
                if(grid[i][j] > 0)
                    expand(i, j, dist);
        
        // Step3. nextGrid 값을 grid로 업데이트
        for(int i = 0; i < n; i++)
            for(int j = 0; j < n; j++)
                if(nextGrid[i][j] > 0)
                    grid[i][j] = 1;
    }

    public static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}