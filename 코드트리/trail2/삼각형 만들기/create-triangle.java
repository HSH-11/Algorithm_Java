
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

        int ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {

                    // i가 직각 꼭짓점
                    if (x[i] == x[j] && y[i] == y[k]) {
                        int w = Math.abs(x[i] - x[k]);
                        int h = Math.abs(y[i] - y[j]);
                        ans = Math.max(ans, w * h);
                    }

                    if (x[i] == x[k] && y[i] == y[j]) {
                        int w = Math.abs(x[i] - x[j]);
                        int h = Math.abs(y[i] - y[k]);
                        ans = Math.max(ans, w * h);
                    }

                    // j가 직각 꼭짓점
                    if (x[j] == x[i] && y[j] == y[k]) {
                        int w = Math.abs(x[j] - x[k]);
                        int h = Math.abs(y[j] - y[i]);
                        ans = Math.max(ans, w * h);
                    }

                    if (x[j] == x[k] && y[j] == y[i]) {
                        int w = Math.abs(x[j] - x[i]);
                        int h = Math.abs(y[j] - y[k]);
                        ans = Math.max(ans, w * h);
                    }

                    // k가 직각 꼭짓점
                    if (x[k] == x[i] && y[k] == y[j]) {
                        int w = Math.abs(x[k] - x[j]);
                        int h = Math.abs(y[k] - y[i]);
                        ans = Math.max(ans, w * h);
                    }

                    if (x[k] == x[j] && y[k] == y[i]) {
                        int w = Math.abs(x[k] - x[i]);
                        int h = Math.abs(y[k] - y[j]);
                        ans = Math.max(ans, w * h);
                    }
                }
            }
        }

        System.out.println(ans);
    }
}
