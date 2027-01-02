import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Main {
    static int k, n;
    static int[] selected;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        k = Integer.parseInt(st.nextToken());
        n = Integer.parseInt(st.nextToken());

        selected = new int[n];

        choose(0);

        System.out.print(sb);
    }

    private static void choose(int cnt) {
        if (cnt == n) {
            for (int i = 0; i < n; i++) {
                sb.append(selected[i]).append(" ");
            }
            sb.append("\n");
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