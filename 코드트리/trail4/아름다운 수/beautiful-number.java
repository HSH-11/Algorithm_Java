import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    static int n;
    static int answer = 0;
    static final ArrayList<Integer> curr = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        dfs(0);     
        System.out.print(answer);
    }

    private static void dfs(int depth) {
        if (depth == n) {
            if (isBeautiful()) {
                answer++;
            }
            return;
        }

        for (int d = 1; d <= 4; d++) {
            curr.add(d);
            dfs(depth + 1);
            curr.remove(curr.size() - 1);
        }
    }

    private static boolean isBeautiful() {
        int idx = 0;
        int size = curr.size();

        while (idx < size) {
            int digit = curr.get(idx);
            int cnt = 0;

            while (idx < size && curr.get(idx) == digit) {
                cnt++;
                idx++;
            }

            if (cnt % digit != 0)
                return false;
        }

        return true;
    }
}