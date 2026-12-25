import java.util.Scanner;

public class Main {
    static int n, m;
    static int[] bombs;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        bombs = new int[n];

        for (int i = 0; i < n; i++) {
            bombs[i] = sc.nextInt();
        }
        
    
        while (true) {
            boolean exploded = explode();

            if (!exploded)
                break;
            
            gravity();
        
        }

        int cnt = 0;

        for (int i = 0; i < n; i++) {
            if (bombs[i] != 0) {
                cnt++;
            }
        }

        System.out.println(cnt);

        for (int i = 0; i < n; i++) {
            if (bombs[i] != 0) {
                System.out.println(bombs[i]);
            }
        }

        
    }

    public static boolean explode() {
        boolean exploded = false;

        int idx = 0;

        while (idx < n) {

            // 이미 제거된 폭탄은 건너뛰기
            if (bombs[idx] == 0) {
                idx++;
                continue;
            }

            int end = idx + 1;

            // 같은 숫자가 연속되는 구간 탐색
            while (end < n && bombs[idx] == bombs[end])
                end++;
            
            // 연속된 개수가 m개 이상이면 제거
            if (end - idx >= m) {
                for (int i = idx; i < end; i++) {
                    bombs[i] = 0;
                }

                exploded = true;
            }

            idx = end;
        }

        return exploded;
    }

    // 중력 적용: 폭탄을 배열 뒤쪽으로 이동
    public static void gravity() {
        int write = n - 1;

        for (int read = n - 1; read >= 0; read--) {
            if (bombs[read] != 0) {
                bombs[write] = bombs[read];
                write--;
            }
        }

        // 앞쪽 빈 공간을 0으로 초기화
        while (write >= 0) {
            bombs[write] = 0;
            write--;
        }
    }
}