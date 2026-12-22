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

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {

                if (r + 2 >= n || c + 2 >= n)
                    continue;

                int cnt = getNumOfCoin(r, c);
                result = Math.max(result, cnt);
            }
        }

        System.out.print(result);
        
    }


    public static int getNumOfCoin (int r, int c) {
        int cnt = 0;
        for (int i = r; i <= r + 2; i++) {
            for (int j = c; j <= c + 2; j++) {
                if (grid[i][j] == 1)
                    cnt++;
            }
        }

        return cnt;
    }
}