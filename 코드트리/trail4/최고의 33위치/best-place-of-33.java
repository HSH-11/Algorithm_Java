import java.util.Scanner;
public class Main {

    static int n;
    static int[][] grid;
    static int result = Integer.MIN_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        grid = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        for (int r = 0; r < n - 2; r++) {
            for (int c = 0; c < n - 2; c++) {
                int cnt = count(r, c);
                result = Math.max(result, cnt);
            }
        }

        System.out.print(result);
        
    }

    // public static boolean inRange (int x, int y) {
    //     return ( x >= 0 && x + 2 < n && y >= 0 && y + 2 < n);
    // }

    public static int count (int x, int y) {
        int cnt = 0;
        for (int i = x; i <= x + 2; i++) {
            for (int j = y; j <= y + 2; j++) {
                if (grid[i][j] == 1)
                    cnt++;
            }
        }

        return cnt;
    }
}