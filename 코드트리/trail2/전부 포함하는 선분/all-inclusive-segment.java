import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x1 = new int[n];
        int[] x2 = new int[n];
        for (int i = 0; i < n; i++) {
            x1[i] = sc.nextInt();
            x2[i] = sc.nextInt();
        }

        int ans = 100;

        // 제외할 선분 i
        for (int i = 0; i < n; i++) {
            int minX1 = 101;
            int maxX2 = 0;
            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                minX1 = Math.min(x1[j], minX1);
                maxX2 = Math.max(x2[j], maxX2);

            }

            ans = Math.min(ans, maxX2 - minX1);
        }

        System.out.print(ans);
    }
}
