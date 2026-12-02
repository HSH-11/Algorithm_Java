import java.util.Scanner;
public class Main {
    static final int MAX = 1000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] h = new int[n];
        for (int i = 0; i < n; i++) {
            h[i] = sc.nextInt();
        }
        
        int ans = 0;

        for (int s = 0; s <= MAX + 1; s++) {
            boolean isSequential = false;
            int cnt = 0;
            for (int i = 0; i < n; i++) {
                if (h[i] > s) {
                    if (!isSequential) {
                        cnt++;
                    }

                    isSequential = true;
                        
                }
                else
                    isSequential = false;
            }
            ans = Math.max(ans, cnt);
        }

        System.out.print(ans);
    }
}