import java.util.Scanner;

public class Main {
    static char[] str;
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String A = sc.next();
        str = A.toCharArray();
        n = str.length;

        int ans = Integer.MAX_VALUE;

        // k번 오른쪽으로 회전
        for (int k = 0; k < n; k++) {
            ans = Math.min(ans, encoding(k));
        }

        System.out.println(ans);
    }

    public static int encoding(int k) {
        StringBuilder sb = new StringBuilder();

        int prev = 0;

        for (int i = 1; i < n; i++) {
            char curr = str[(i - k + n) % n];
            char before = str[(prev - k + n) % n];

            if (curr == before)
                continue;

            sb.append(before).append(i - prev);
            prev = i;
        }

        // 마지막 그룹 처리
        char last = str[(prev - k + n) % n];
        sb.append(last).append(n - prev);

        return sb.length();
    }
}