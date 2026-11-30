import java.util.Scanner;

public class Main {
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int a2 = sc.nextInt();
        int b2 = sc.nextInt();
        int c2 = sc.nextInt();
        
        int ans = 0;

        // 모든 자물쇠 조합 탐색
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                for (int k = 1; k <= n; k++) {

                    // 첫 번째 조합 거리 확인
                    boolean first = distance(i, a) <= 2 && distance(j, b) <= 2 && distance(k, c) <= 2;

                    // 두 번째 조합 거리 확인
                    boolean second = distance(i, a2) <= 2 && distance(j, b2) <= 2 && distance(k, c2) <= 2;

                    if (first || second) ans++;
                }
            }
        }

        System.out.print(ans);
        
    }

    public static int distance(int a, int b) {
        return Math.min(Math.abs(a - b), n - Math.abs(a - b));
    }
}