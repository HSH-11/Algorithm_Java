import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] x = new int[N];
        int[] y = new int[N];
        for (int i = 0; i < N; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }
        
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < N; i++) {
            int min_x = Integer.MAX_VALUE;
            int max_x = Integer.MIN_VALUE;
            int min_y = Integer.MAX_VALUE;
            int max_y = Integer.MIN_VALUE;

            for (int j = 0; j < N; j++) {
                if (i == j) continue;

                min_x = Math.min(min_x, x[j]);
                max_x = Math.max(max_x, x[j]);
                min_y = Math.min(min_y, y[j]);
                max_y = Math.max(max_y, y[j]);

            }

            ans = Math.min(ans, (max_y - min_y) * (max_x - min_x));
        }

        System.out.print(ans);
    }
}