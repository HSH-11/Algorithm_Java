
import java.util.Scanner;

public class Main {
    static int n, m;
    static int[] a, b;
    static int[] selected;
    static int[] original;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        a = new int[m + 1];
        b = new int[m + 1];

        selected = new int[m];
        original = new int[n + 1];

        // 가로줄 정보 입력
        for (int i = 1; i <= m; i++) {
            a[i] = sc.nextInt();
            b[i] = sc.nextInt();
        }

        // 모든 가로줄을 사용했을 때의 결과 저장
        for (int i = 1; i <= n; i++) {
            original[i] = simulateAll(i);
        }

        // 가로줄을 0개부터 m개까지 선택
        for (int cnt = 0; cnt <= m; cnt++) {
            if (choose(cnt, 0, 1)) {
                System.out.println(cnt);
                return;
            }
        }
    }

    // 조합으로 가로줄 선택
    private static boolean choose(int cnt, int depth, int start) {

        // 필요한 개수만큼 선택 완료
        if (depth == cnt) {
            return check(cnt);
        }

        for (int i = start; i <= m; i++) {
            selected[depth] = i;

            if (choose(cnt, depth + 1, i + 1)) {
                return true;
            }
        }

        return false;
    }

    // 모든 가로줄을 사용한 사다리 시뮬레이션
    private static int simulateAll(int start) {
        int pos = start;

        for (int level = 1; level <= 15; level++) {
            for (int i = 1; i <= m; i++) {

                if (b[i] != level) {
                    continue;
                }

                if (pos == a[i]) {
                    pos++;
                }
                else if (pos == a[i] + 1) {
                    pos--;
                }
            }
        }

        return pos;
    }

    // 선택한 가로줄만 사용한 사다리 시뮬레이션
    private static int simulate(int start, int cnt) {
        int pos = start;

        for (int level = 1; level <= 15; level++) {
            for (int i = 0; i < cnt; i++) {

                int idx = selected[i];

                if (b[idx] != level) {
                    continue;
                }

                if (pos == a[idx]) {
                    pos++;
                }
                else if (pos == a[idx] + 1) {
                    pos--;
                }
            }
        }

        return pos;
    }

    // 처음 결과와 동일한지 확인
    private static boolean check(int cnt) {

        for (int i = 1; i <= n; i++) {
            int result = simulate(i, cnt);

            if (result != original[i]) {
                return false;
            }
        }

        return true;
    }
}
