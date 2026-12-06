import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x1 = new int[n];
        int[] x2 = new int[n];
        int[] sec = new int[102];

        for (int i = 0; i < n; i++) {
            x1[i] = sc.nextInt();
            x2[i] = sc.nextInt();
            sec[x1[i]]++;
            sec[x2[i] + 1]--;
        }

        int cnt = 0;
        for (int i = 1; i <= 100; i++) {
            cnt += sec[i];
            if (cnt == n) {
                System.out.print("Yes");
                return;
            }
        }


        System.out.print("No");
        
    }
}