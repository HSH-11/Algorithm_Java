
import java.util.Scanner;

public class Main {

    static int n, m, q;
    static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();
        q = sc.nextInt();

        grid = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < q; i++) {
            int r = sc.nextInt();
            char d = sc.next().charAt(0);

            simulate(r, d);
        }

        // 결과 출력
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    // 시뮬레이션
    public static void simulate(int r, char d) {

        // 최초 행 회전
        if (d == 'L')
            moveToRight(r);
        else
            moveToLeft(r);

        // 위쪽 전파
        moveToUp(r, r - 1, d);

        // 아래쪽 전파
        moveToDown(r, r + 1, d);
    }

    // 위쪽 전파
    public static void moveToUp(int r1, int r2, char d) {

        if (r2 < 1)
            return;

        // 바람 방향 반전
        d = (d == 'L') ? 'R' : 'L';

        if (!isSame(r1, r2))
            return;

        if (d == 'L')
            moveToRight(r2);
        else
            moveToLeft(r2);

        moveToUp(r2, r2 - 1, d);
    }

    // 아래쪽 전파
    public static void moveToDown(int r1, int r2, char d) {

        if (r2 > n)
            return;

        // 바람 방향 반전
        d = (d == 'L') ? 'R' : 'L';

        if (!isSame(r1, r2))
            return;

        if (d == 'L')
            moveToRight(r2);
        else
            moveToLeft(r2);

        moveToDown(r2, r2 + 1, d);
    }

    // 같은 열에 같은 숫자가 존재하는지 확인
    public static boolean isSame(int r1, int r2) {

        for (int j = 1; j <= m; j++) {
            if (grid[r1][j] == grid[r2][j])
                return true;
        }

        return false;
    }

    // 왼쪽으로 이동
    public static void moveToLeft(int r) {

        int temp = grid[r][1];

        for (int j = 1; j < m; j++) {
            grid[r][j] = grid[r][j + 1];
        }

        grid[r][m] = temp;
    }

    // 오른쪽으로 이동
    public static void moveToRight(int r) {

        int temp = grid[r][m];

        for (int j = m; j > 1; j--) {
            grid[r][j] = grid[r][j - 1];
        }

        grid[r][1] = temp;
    }
}
