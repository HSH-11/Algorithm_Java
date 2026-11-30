import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int[] x = new int[n];
        char[] c = new char[n];
        
        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            c[i] = sc.next().charAt(0);
        }

        // 위치순 정렬
        Integer[] idx = new Integer[n];

        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) -> x[a] - x[b]);

        int ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                int countG = 0;
                int countH = 0;

                for (int k = i; k <= j; k++) {
                    if (c[idx[k]] == 'G') {
                        countG++;
                    } else {
                        countH++;
                    }
                }

                if (countG == 0 || countH == 0 || countG == countH) {
                    int distance = x[idx[j]] - x[idx[i]];

                    ans = Math.max(ans, distance);
                }
            }
        }

        System.out.print(ans);
        
    }
}