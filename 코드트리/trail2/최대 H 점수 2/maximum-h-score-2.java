import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int l = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        int ans = Integer.MIN_VALUE;
        
        for (int h = 0; h <= n; h++) {
            int count = 0;
            int upgrade = 0;

            for (int i = 0; i < n; i++) {

                // H이상인 원소 개수
                if (a[i] >= h)
                    count++;
                // H-1인 원소 개수
                if (a[i] == h - 1)
                    upgrade++;

            }

            if (count + Math.min(l, upgrade) >= h)
                ans = h;
        }

        System.out.print(ans);

    }
}