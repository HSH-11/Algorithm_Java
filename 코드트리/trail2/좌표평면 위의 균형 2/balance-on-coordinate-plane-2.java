import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            y[i] = sc.nextInt();
        }
        
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i <= 100; i += 2) {
            for (int j = 0; j <= 100; j += 2) {
                int n1 = 0;
                int n2 = 0;
                int n3 = 0;
                int n4 = 0;

                for (int k = 0; k < n; k++) {
                    // 1사분면
                    if (x[k] > i && y[k] > j) {
                        n1++;
                    } // 2사분면
                    else if (x[k] > i && y[k] < j) {
                        n2++;
                    }
                    else if (x[k] < i && y[k] < j) {
                        n3++;
                    }
                    else {
                        n4++;
                    }
                }

                int max = Math.max(n1, Math.max(n2, Math.max(n3,n4)));

                ans = Math.min(ans, max);
            }
        }

        System.out.print(ans);
    }
}