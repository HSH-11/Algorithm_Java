import java.util.Scanner;
public class Main {

    static int c, g, h;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        c = sc.nextInt();
        g = sc.nextInt();
        h = sc.nextInt();

        int[] ta = new int[n];
        int[] tb = new int[n];

        for (int i = 0; i < n; i++) {
            ta[i] = sc.nextInt();
            tb[i] = sc.nextInt();
        }

        int ans = 0;

        for (int t = -1; t <= 1001; t++) {
            int workload = 0;

            for (int i = 0; i < n; i++) {            
                workload += getWorkload(t, ta[i], tb[i]);
            }

            ans = Math.max(ans, workload);
        }

        System.out.print(ans);
            
    }

    public static int getWorkload (int t, int a, int b) {

        if (t > b)
            return h;
        else if (a <= t && t <= b)
            return g;
        else 
            return c;
    }
}