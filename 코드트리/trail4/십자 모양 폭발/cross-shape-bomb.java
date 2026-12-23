import java.util.Scanner;

public class Main {
    
    static int n;
    static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        grid = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++)
            for (int j = 1; j <= n; j++)
                grid[i][j] = sc.nextInt();

        int r = sc.nextInt();
        int c = sc.nextInt();

        remove(r, c);

        gravity();


        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(grid[i][j] + " ");
            }      
            System.out.println();
        }

    }

    public static void remove(int r, int c) {
        int num = grid[r][c] - 1;

        int[] temp = new int[n + 1];

        int c1 = Math.max(c - num, 1);
        int c2 = Math.min(c + num, n);

        int r1 = Math.max(r - num, 1);
        int r2 = Math.min(r + num, n);

        // 가로 폭발
        for (int j = c1; j <= c2; j++)
            grid[r][j] = 0;
        
        // 세로 폭발
        for (int i = r1; i <= r2; i++)
            grid[i][c] = 0;

    }

    public static void gravity() {

        for (int j = 1; j <= n; j++) {
            
            int endOfArray = n;

            for (int i = n; i >= 1; i--) {

                if (grid[i][j] != 0) {
                    grid[endOfArray][j] = grid[i][j];
                    endOfArray--;
                }
            }

            // 남은 위쪽 공간 0으로 채우기
            while (endOfArray >= 1) {
                grid[endOfArray][j] = 0;
                endOfArray--;
            }
        }
    }
}