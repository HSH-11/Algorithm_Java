import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] A = new int[N];
        int[] B = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
            B[i] = sc.nextInt();
        }
        
        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < N; i++) {
            int[] diff = new int[1001];

            // i번 개발자를 제외한 근무 구간 표시
            for (int j = 0; j < N; j++) {
                if (i == j) continue;

                diff[A[j]]++;
                diff[B[j]]--;

            }

            // 누적합으로 실제 근무 인원 계산
            int workers = 0;
            int time = 0;

            for (int t = 0; t < 1001; t++) {
                workers += diff[t];

                if (workers > 0) time++;
            }

            ans = Math.max(ans, time);
            
        }

        System.out.print(ans);
    }
}