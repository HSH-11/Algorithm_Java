import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            b[i] = sc.nextInt();
        }
        
        int ans = 0;

        for (int x = 1; x <= 10000; x++) {
            int num = x;
            boolean isMagicNum = true;
            for (int i = 0; i < n; i++) {
                num *= 2;
                if (a[i] <= num && num <= b[i]) {
                    continue;
                }
                isMagicNum = false;
                break;
            }

            if (isMagicNum) {
                ans = x;
                break;
            }

        }

        System.out.print(ans);
    }
}