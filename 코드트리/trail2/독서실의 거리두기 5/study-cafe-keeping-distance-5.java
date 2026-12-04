import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String seat = sc.next();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = seat.charAt(i) - '0';
        }
        
        int ans = 0;
        
        for (int i = 0; i < n; i++) {
            if (arr[i] == 1)
                continue;

            arr[i] = 1;

            int minDist = Integer.MAX_VALUE;
            int prev = -1;

            for (int j = 0; j < n; j++) {
                if (arr[j] == 1) {
                    if (prev != -1) {
                        minDist = Math.min(minDist, j - prev);
                    }

                    prev = j;
                }
            }

            ans = Math.max(ans, minDist);

            arr[i] = 0;
        }

        System.out.print(ans);
     
    }
}