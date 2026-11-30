import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int h = sc.nextInt();
        int t = sc.nextInt();

        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int ans = Integer.MAX_VALUE;

        // 연속 구간의 시작 위치
        for (int i = 0; i <= n - t; i++) {
            int sum = 0;

            // 길이 T인 구간의 변경 비용 계산
            for (int j = i; j < i + t; j++) {
                sum += Math.abs(arr[j] - h);
            }

            ans = Math.min(ans, sum);
        }

        System.out.println(ans);
    }
}