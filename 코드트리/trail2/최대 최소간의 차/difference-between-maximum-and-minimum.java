import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

        }

        int ans = Integer.MAX_VALUE;

        for (int low = 1; low <= 100000; low++) {
            int high = low + k;
            int cost = 0;

            for (int i = 0; i < n; i++) {
                if (arr[i] < low)
                    cost += low - arr[i];
                else if (arr[i] > high)
                    cost += arr[i] - high;
            }

            ans = Math.min(cost, ans);
        }
        
        System.out.print(ans);
    }
}