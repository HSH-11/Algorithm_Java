import java.util.Arrays;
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
        
        Arrays.sort(arr);

        int ans = 0;
        int right = 0;

        for (int left = 0; left < n; left++) {

            while (right < n && arr[right] - arr[left] <= k) {
                right++;
            }

            ans = Math.max(ans, right - left);
        }

        System.out.print(ans);

    }
}