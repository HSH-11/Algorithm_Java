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

        boolean possible = false;

        int ans = 0;

        // 22개의 직선 중 3개 선택
        for (int i = 0; i < 22; i++) {
            for (int j = i; j < 22; j++) {
                for (int k = j + 1; k < 22; k++) {

                    boolean valid = true;

                    // 모든 점이 선택한 직선 중 하나 위에 있는지 확인
                    for (int p = 0; p < n; p++) {
                        boolean covered = false;

                        // i번 직선
                        if (i < 11 && x[p] == i) {
                            covered = true;
                        }
                        else if (i >= 11 && y[p] == i - 11) {
                            covered = true;
                        }

                        // j번 직선
                        if (j < 11 && x[p] == j)
                            covered = true;
                        else if (j >= 11 && y[p] == j - 11)
                            covered = true;

                        // k번 직선
                        if (k < 11 && x[p] == k)
                            covered = true;
                        else if (k >= 11 && y[p] == k - 11)
                            covered = true;

                        if (!covered) {
                            valid = false;
                            break;
                        }
                    }

                    if (valid)
                        ans = 1;
                }
            }
        }

        System.out.print(ans);
         
    }
}