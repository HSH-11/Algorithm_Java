import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int ans = 0;
        int i = 0;

        while (i < n) {

            if (arr[i] == 0) {
                i++;
                continue;
            }

            // 가장 왼쪽 사람을 커버할 수 있는 가장 오른쪽 위치에 설치
            int install = Math.min(i + m, n - 1);

            ans++;

            // 설치한 와이파이가 커버하는 마지막 위치
            int right = Math.min(install + m, n - 1);

            i = right + 1;
        }

        System.out.print(ans);

        
    }  
}