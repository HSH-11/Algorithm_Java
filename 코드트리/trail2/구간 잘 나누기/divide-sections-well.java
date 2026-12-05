import java.util.Scanner;
public class Main {

    static final int MAX_N = 100;
    static final int MAX_A = 10000;

    static int n, m;
    static int[] a = new int[MAX_N];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        
        int ans = MAX_A;
        for (int i = 1; i <= MAX_A; i++) {
            // 구간의 합의 최댓값이 i일 때

            boolean possible = true; // 구간을 나눌 수 있는지
            int section = 1; // 나뉘어져야 하는 구간의 개수

            int cnt = 0;
            for (int j = 0; j < n; j++) {
                // 숫자 하나가 i보다 크면 구간을 나눌 수 없음
                if (a[j] > i) {
                    possible = false;
                    break;
                }

                // j번째 숫자가 들어갔을 때 i보다 커지면
                // j번째 숫자부터 다음 구간으로 만들기
                if (cnt + a[j] > i) {
                    cnt = 0;
                    section++;
                }

                // 이번 구간에 j번째 숫자 집어 넣기
                cnt += a[j];
            }

            if (possible && section <= m) {
                ans = i;
                break;
            }
        }

        System.out.print(ans);
    }
}