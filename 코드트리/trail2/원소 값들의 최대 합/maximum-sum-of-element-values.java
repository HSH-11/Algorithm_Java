import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] arr = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int ans = 0;

        for (int i = 1; i <= n; i++) {
            // 시작 위치 i
            int sum = 0;
            int cnt = m;
            int pos = i;

            while (cnt-- > 0) {
                sum += arr[pos];
                pos = arr[pos];
            }

            ans = Math.max(sum, ans);
        }

        System.out.print(ans);
    }
}