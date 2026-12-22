import java.util.Scanner;
  
public class Main {

    static int n, m;
    static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        
        
        int cnt = 0;

        // 가로
        for (int i = 0; i < n; i++) {
            int prev = 0;
            int len = 1;
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == prev) {
                    len++;
                    if (len >= m) {
                        cnt++;
                        break;
                    }
                    continue;
                }

                if (len >= m) {
                    cnt++;
                    break;        
                }

                prev = grid[i][j];
                len = 1;

            }
        }

        for (int i = 0; i < n; i++) {
            int prev = 0;
            int len = 1;
            for (int j = 0; j < n; j++) {
                if (grid[j][i] == prev) {
                    len++;
                    if (len >= m) {
                        cnt++;
                        break;
                    }
                    continue;
                }

                if (len >= m) {
                    cnt++;
                    break;          
                }
        
                prev = grid[j][i];
                len = 1;

            }

        }

        System.out.print(cnt);
        
    }

    
}