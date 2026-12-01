import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();
        int[] p = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = sc.nextInt();
        }

        int ans = 0;

        Arrays.sort(p);
        
        for (int i = 0; i < n; i++) {
            int cnt = 0;
            int remain = b;

            for (int j = 0; j < n; j++) {
                int price = p[j];

                if (i == j) {
                    price /= 2;
                }
                
                remain -= price;

                if (remain >= 0)
                    cnt++;
                else
                    break;

            }

            ans = Math.max(ans, cnt);
        }

        System.out.print(ans);
    }
}