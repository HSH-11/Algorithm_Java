import java.util.Scanner;

public class Main {

    static final int MAX_DIST = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }
    
        int ans = MAX_DIST;

        for (int i = 1; i < n - 1; i++) {
            int sum = 0;
            int curX = x[0];
            int curY = y[0];

            for (int j = 1; j < n - 1; j++) {
                if (i == j) continue;

                sum += Math.abs(x[j] - curX) + Math.abs(y[j] - curY);
                curX = x[j];
                curY = y[j];

            }
            sum += Math.abs(x[n - 1] - curX) + Math.abs(y[n - 1] - curY);
            ans = Math.min(ans, sum);
        }

        System.out.print(ans);
    }
}