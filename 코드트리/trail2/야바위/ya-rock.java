import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        int[] c = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            b[i] = sc.nextInt();
            c[i] = sc.nextInt();
        }
        
        int ans = 0;

        for (int start = 1; start <= 3; start++) {
            int stone = start;
            int score = 0;

            for (int i = 0; i < n; i++) {

                // 컵 교환
                if (stone == a[i]) {
                    stone = b[i];
                }
                else if (stone == b[i]) {
                    stone = a[i];
                }

                if (stone == c[i]) {
                    score++;
                }
            }

            ans = Math.max(ans, score);
        }

        System.out.print(ans);
    }
}