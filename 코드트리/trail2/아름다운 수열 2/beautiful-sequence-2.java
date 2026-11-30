import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] A = new int[N];
        for (int i = 0; i < N; i++)
            A[i] = sc.nextInt();
        int[] B = new int[M];
        for (int i = 0; i < M; i++)
            B[i] = sc.nextInt();

        // B의 숫자별 등장 횟수
        int[] target = new int[101];

        for (int i = 0; i < M; i++) {
            target[B[i]]++;
        }
        
        int ans = 0;

        for (int i = 0; i <= N - M; i++) {
            int[] count = new int[101];

            // 현재 구간의 숫자별 등장 횟수
            for (int j = i; j < i + M; j++) {
                count[A[j]]++;
            }

            // B와 등장 횟수 비교
            boolean isBeautiful = true;

            for (int j = 1; j <= 100; j++) {
                if (target[j] != count[j]) {
                    isBeautiful = false;
                    break;
                }
            }

            if (isBeautiful) {
                ans++;
            }             
        }

        System.out.print(ans);
    }
}