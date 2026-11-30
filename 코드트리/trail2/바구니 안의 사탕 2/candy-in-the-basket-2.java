import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // 바구니 수
        int k = sc.nextInt(); // 간격
        int[] candies = new int[101];

        for (int i = 0; i < n; i++) {
            int c = sc.nextInt();
            int pos = sc.nextInt();

            candies[pos] += c;
        }

        int ans = 0;

        // 중심 위치 c 탐색
        for (int i = 0; i <= 100; i++) {
            int sum = 0;

            int start = Math.max(0, i - k);
            int end = Math.min(100, i + k);

            for (int j = start; j <= end; j++) {
                sum += candies[j];
            }

            ans = Math.max(ans, sum);
        }

        System.out.print(ans);
    }
}