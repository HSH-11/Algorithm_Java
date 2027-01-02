import java.util.Scanner;

public class Main {
    static int k, n;
    static int[] selected;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        k = sc.nextInt();
        n = sc.nextInt();

        selected = new int[n];

        choose(0);
    }

    private static void choose(int cnt) {
        if (cnt == n) {
            for (int i = 0; i < n; i++) {
                System.out.print(selected[i] + " ");
            }
            System.out.println();
            return;
        }

        for (int i = 1; i <= k; i++) {

            // 연속으로 같은 숫자가 3번 나오는 경우 제외
            if (cnt >= 2) {
                if (selected[cnt - 1] == i && selected[cnt - 2] == i) {
                    continue;
                }
            }

            selected[cnt] = i;
            choose(cnt + 1);
        }
    }
}