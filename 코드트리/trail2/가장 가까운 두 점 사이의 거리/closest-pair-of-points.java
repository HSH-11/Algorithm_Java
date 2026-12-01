import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }
        
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int x1 = x[i];
            int y1 = y[i];
            for (int j = i + 1; j < n; j++) {
                int x2 = x[j];
                int y2 = y[j];

                int dist = (int) Math.pow(x2 - x1, 2) + (int) Math.pow(y2 - y1, 2);

                ans = Math.min(ans, dist);
            }
        }

        System.out.print(ans);
        
    }
}