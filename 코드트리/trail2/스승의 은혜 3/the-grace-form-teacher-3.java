import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int b = sc.nextInt();

        int[] p = new int[n];
        int[] s = new int[n];

        for(int i = 0; i < n; i++){
            p[i] = sc.nextInt();
            s[i] = sc.nextInt();
        }
        
        int ans = 0;

        for (int i = 0; i < n; i++) {
            int[] cost = new int[n];

            for (int j = 0; j < n; j++) {
                cost[j] = p[j] + s[j];

                if (i == j) {
                    cost[j] = p[j] / 2 + s[j];
                }
            }

            Arrays.sort(cost);

            int remain = b;
            int cnt = 0;

            for (int j = 0; j < n; j++) {
                if (remain >= cost[j]) {
                    remain -= cost[j];
                    cnt++;
                } else {
                    break;
                }
            }

            ans = Math.max(ans, cnt);

        }

        System.out.print(ans);

    }
}