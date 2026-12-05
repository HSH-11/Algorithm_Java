import java.util.Scanner;
import java.util.regex.Matcher;

public class Main {
    static final int DIFF = 17;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int ans = Integer.MAX_VALUE;

        for (int low = 0; low <= 100 - DIFF; low++) {
            int high = low + DIFF;
            int cost = 0;
            
            for (int i = 0; i < n; i++) {
                if (arr[i] < low) {
                    cost += (low - arr[i]) * (low - arr[i]);
                }
                else if (arr[i] > high) {
                    cost += (arr[i] - high) * (arr[i] - high);
                }
            }

            ans = Math.min(ans, cost);
        }

        System.out.print(ans);
        
    }
}