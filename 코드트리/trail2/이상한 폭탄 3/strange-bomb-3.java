import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] bombs = new int[n];
        for (int i = 0; i < n; i++)
            bombs[i] = sc.nextInt();

        boolean[] check = new boolean[n];

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n && j <= i + k; j++) {
                
                if (bombs[i] == bombs[j]) {
                    check[i] = true;
                    check[j] = true;
                }
            }
        }

        int[] cnt = new int[1000001];

        for (int i = 0; i < n; i++) {
            if (check[i]) {
                cnt[bombs[i]]++;
            }
        }

        int maxCount = 0;
        int ans = 0;

        for (int i = 1; i <= 1000000; i++) {
            if (cnt[i] >= maxCount && cnt[i] > 0) {
                ans = i;
                maxCount = cnt[i];
            }
        }

        System.out.print(ans);
    }
}