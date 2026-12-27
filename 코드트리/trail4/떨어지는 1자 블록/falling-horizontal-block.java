import java.util.Scanner;
public class Main {
    static int n, m, k;
    static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        k = sc.nextInt() - 1;

        grid = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        simulate();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(grid[i][j] + " ");  
            }
            System.out.println();
        }

    }

    public static void simulate() {

        // 채워야하는 행 탐색
        int row = search();
        // 행 채우기
        drop(row);
    }

    public static int search() {
        for (int i = 0; i < n; i++) {
            for (int j = k; j < k + m; j++) {
                if (grid[i][j] == 1)
                    return i - 1;
            }
        }

        return n - 1;
    }

    public static void drop(int row) {
        for (int j = k; j < k + m; j++) {
            grid[row][j] = 1;
        }
    }
}