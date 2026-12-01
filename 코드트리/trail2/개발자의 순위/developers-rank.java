import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int[][] arr = new int[k][n];
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        
        int ans = 0;

        for (int a = 1; a <= n; a++) {
            for (int b = 1; b <= n; b++) {
                if (a == b) continue;

                boolean valid = true;

                for (int i = 0; i < k; i++) {
                    int rankA = -1;
                    int rankB = -1;

                    for (int j = 0; j < n; j++) {
                        if (arr[i][j] == a) rankA = j;
                        if (arr[i][j] == b) rankB = j;
                    }

                    if (rankA > rankB) {
                        valid = false;
                        break;
                    }
                }

                if (valid) ans++;
            }
        }

        System.out.print(ans);
    }
}