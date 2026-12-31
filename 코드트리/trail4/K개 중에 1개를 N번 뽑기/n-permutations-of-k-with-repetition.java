import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static int n, k;
    static ArrayList<Integer> selected = new ArrayList<>();
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        k = sc.nextInt();
        n = sc.nextInt();
        
        choose(0);
        System.out.print(sb);
    }

    private static void choose (int cnt) {
        if (cnt == n) {
            for (int i = 0; i < selected.size(); i++) {
                if (i > 0) sb.append(' ');
                sb.append(selected.get(i));
            }
            sb.append('\n');
            return;
        }

        for (int i = 1; i <= k; i++) {
            selected.add(i);
            choose(cnt + 1);
            selected.remove(selected.size() - 1);
        }
    }
}