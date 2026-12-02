import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        int max = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            max = Math.max(max, arr[i]);
        }
        
        int ans = 0;

        int[] cnt = new int[max];

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int num = arr[i] + arr[j];
                if (num % 2 == 0) {
                    cnt[num / 2]++;
                }
            }
        }

        for (int i = 0; i < max; i++) {
            ans = Math.max(ans, cnt[i]);
        }

        System.out.print(ans);
    }
}