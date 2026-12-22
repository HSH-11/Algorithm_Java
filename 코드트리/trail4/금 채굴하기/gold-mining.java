import java.util.Scanner;

public class Main {

    static int n, m;
    static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt(); // 금 1개의 가격
        grid = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        int answer = 0;

        for (int k = 0; k <= 2 * (n - 1); k++) {

            int cost = k * k + (k + 1) * (k + 1);

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    int gold = 0;

                    for (int x = 0; x < n; x++) {
                        for (int y = 0; y < n; y++) {

                            int dist = Math.abs(x - i) + Math.abs(y - j);

                            if (dist <= k && grid[x][y] == 1)
                                gold++;
                        }
                    }

                    int profit = gold * m - cost;

                    if (profit >= 0) {
                        answer = Math.max(answer, gold);
                    }
                }              
            }          
        }

        System.out.print(answer);

    }   
}