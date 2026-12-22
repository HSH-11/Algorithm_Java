import java.util.Scanner;
public class Main {
    static final int DIR_NUM = 4;
    static int[][] grid;

    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
       
        int ans = 0;
 
        for (int r = 0; r < n; r++)
            for (int c = 0; c < n; c++)
                for (int k = 1; k < n; k++) // 1과 3번 방향 길이
                    for (int l = 1; l < n; l++) // 2와 4번 방향 길이
                       ans = Math.max(ans, getScore(r, c, k, l));
                    
                
        System.out.print(ans);

    }

    public static int getScore (int x, int y, int k, int l) {
        int[] dx = new int[] {-1, -1, 1, 1};
        int[] dy = new int[] {1, -1, -1, 1};
        int[] moveNum = new int[] {k, l, k, l};

        int sumOfNums = 0;

        for (int d = 0; d < DIR_NUM; d++) {
            for (int q = 0; q < moveNum[d]; q++) {
                x += dx[d];
                y += dy[d];

                // 경계를 넘어가는 경우면 0을 반환
                if(!inRange(x, y))
                    return 0;

                sumOfNums += grid[x][y];
            }
        }

        return sumOfNums;

    }

    public static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}