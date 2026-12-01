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
        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    int[] range = new int[102]; // 차분 배열
                    for (int l = 0; l < n; l++) {
                        if (i == l || j == l || k == l) continue;

                        range[a[l]]++;
                        range[b[l] + 1]--;

                    }

                    boolean isOverlapped = false;

                    // 누적합
                    int cnt = 0;

                    for (int l = 0; l <= 101; l++) {
                        cnt += range[l];

                        if (cnt > 1) {
                            isOverlapped = true;
                            break;
                        }
                    }

                    if (!isOverlapped) 
                        ans++; 
                }
            }
        }

        System.out.print(ans);
    }
}