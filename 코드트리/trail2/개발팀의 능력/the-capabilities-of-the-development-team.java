import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] ability = new int[5];
        int total = 0;

        for (int i = 0; i < 5; i++) {
            ability[i] = sc.nextInt();
            total += ability[i];
        }

        int ans = Integer.MAX_VALUE;
        
        // 첫 번째 팀
        for (int i = 0; i < 5; i++) {
            for (int j = i + 1; j < 5; j++) {
                int sum1 = ability[i] + ability[j];

                // 두 번째 팀
                for (int k = 0; k < 5; k++) {
                    for (int l = k + 1; l < 5; l++) {
                        if (i == k || i == l || j == k || j == l) continue;

                        int sum2 = ability[k] + ability[l];
                        int sum3 = total - (sum1 + sum2);

                        if (sum1 == sum2 || sum2 == sum3 || sum1 == sum3) continue;

                        int min = Math.min(sum1, Math.min(sum2, sum3));
                        int max = Math.max(sum1, Math.max(sum2, sum3));

                        ans = Math.min(ans, max - min);

                    }
                }
            }
        }

        if (ans == Integer.MAX_VALUE) 
            System.out.print("-1");
        else 
            System.out.print(ans);
      
    }
}