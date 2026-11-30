import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        for(int i = 0; i < n; i++)
            for(int j = 0; j < n; j++)
                arr[i][j] = sc.nextInt();
        

        int ans = 0;

        // 첫 번째 직사각형
        for (int r1 = 0; r1 < n; r1++) {
            for (int c1 = 0; c1 <= n - 3; c1++) {

                // 두 번째 직사각형
                for (int r2 = 0; r2 < n; r2++) {
                    for (int c2 = 0; c2 <= n - 3; c2++) {

                        // 겹치는지 확인
                        boolean overlap =
                            r1 == r2 &&
                            c1 <= c2 + 2 &&
                            c2 <= c1 + 2;

                        if (overlap) continue;

                        int sum = 0;

                        // 첫 번째 직사각형의 동전 개수
                        for (int k = 0; k < 3; k++) {
                            sum += arr[r1][c1 + k];
                        }

                        // 두 번째 직사각형의 동전 개수
                        for (int k = 0; k < 3; k++) {
                            sum += arr[r2][c2 + k];
                        }

                        ans = Math.max(ans, sum);
                    }
                }
            }
        }

        System.out.println(ans);


    }
}