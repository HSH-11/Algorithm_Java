import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String str = sc.next();
        
        int ans = 0;

        for (int s = 1; s <= n; s++) {
            Set<String> set = new HashSet<>();
            for (int i = 0; i <= n - s; i++) {
                String subStr = str.substring(i, i + s);
                set.add(subStr);
            }

            if (set.size() == n - s + 1) {
                ans = s;
                break;
            }
        }

        System.out.print(ans);
    }
}