import java.util.Scanner;
import java.util.Arrays;

public class Main {

    static int n, m;
    static int[] a;
    static int[] b;
    static Integer[] order;

    static int[] selected;
    static int[] original;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        a = new int[m];
        b = new int[m];
        order = new Integer[m];

        selected = new int[m];

        // 가로줄 정보 입력
        for (int i = 0; i < m; i++) {
            a[i] = sc.nextInt() - 1;
            b[i] = sc.nextInt();

            order[i] = i;
        }

        // 높이 순서대로 정렬
        Arrays.sort(order, (o1, o2) -> Integer.compare(b[o1], b[o2]));

        // 처음 사다리의 결과 저장
        original = simulateAll();

        // 가로줄을 0개부터 m개까지 선택
        for (int cnt = 0; cnt <= m; cnt++) {
            if (choose(cnt, 0, 0)) {
                System.out.println(cnt);
                return;
            }
        }
    }

     // 조합 생성
    private static boolean choose(int cnt, int depth, int start) {

        if (depth == cnt) {
            return check(cnt);
        }

        for (int i = start; i < m; i++) {
            selected[depth] = i;

            if (choose(cnt, depth + 1, i + 1)) {
                return true;
            }
        }

        return false;
    }

    // 전체 가로줄 시뮬레이션
    private static int[] simulateAll() {

        int[] num = new int[n];

        for (int i = 0; i < n; i++) {
            num[i] = i;
        }

        for (int i = 0; i < m; i++) {
            int idx = order[i];
            swap(num, a[idx]);
        }

        return num;
    }

    // 선택한 가로줄만 사용하는 시뮬레이션
    private static int[] simulate(int cnt) {

        int[] num = new int[n];

        for (int i = 0; i < n; i++) {
            num[i] = i;
        }

        // 높이 순서대로 가로줄 확인
        for (int i = 0; i < m; i++) {
            int idx = order[i];

            for (int j = 0; j < cnt; j++) {
                if (selected[j] == idx) {
                    swap(num, a[idx]);
                    break;
                }
            }
        }

        return num;
    }

    // 인접한 두 원소 교환
    private static void swap(int[] num, int pos) {
        int temp = num[pos];
        num[pos] = num[pos + 1];
        num[pos + 1] = temp;
    }

    // 처음 결과와 동일한지 검사
    private static boolean check(int cnt) {

        int[] result = simulate(cnt);

        return Arrays.equals(original, result);
    }
}
