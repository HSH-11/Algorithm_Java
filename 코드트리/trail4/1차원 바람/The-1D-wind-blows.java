import java.util.Scanner;

public class Main {

    static int n, m, q;
    static int[][] grid;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        q = sc.nextInt();

        grid = new int[n][m];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grid[i][j] = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int r = sc.nextInt();
            char d = sc.next().charAt(0);

            // 이동
            if (d == 'L') // 왼쪽에서 바람이 불어오는 경우
                moveToRight(r);
            else
                moveToLeft(r);
            
            // 위쪽 바람 전파
            moveToUp(r, r - 1, d);

            // 아래쪽 바람 전파
            moveToDown(r, r + 1, d);
        
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    // 위쪽 전파
    public static void moveToUp (int r1, int r2, char d) {
        
        if (r2 <= 0)
            return;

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
    public static void moveToDown (int r1, int r2, char d) {
        
        if (r2 > n)
            return;

        d = (d == 'L') ? 'R' : 'L';

        if (!isSame(r1, r2))
            return;
        
        if (d == 'L')
            moveToRight(r2);
        else
            moveToLeft(r2);

        moveToDown(r2, r2 + 1, d);
        
    }

    // 같은 열의 같은 수 존재하는지 판별
    public static boolean isSame (int r1, int r2) {
        for (int i = 0; i < m; i++) {
            if (grid[r1 - 1][i] == grid[r2 - 1][i])
                return true;
        }

        return false;
    }


    // 왼쪽으로 이동
    public static void moveToLeft (int r) {
        int temp = grid[r - 1][0];
        
        for (int i = 1; i < m; i++)
            grid[r - 1][i - 1] = grid[r - 1][i];
        
        grid[r - 1][m - 1] = temp;
    }

    // 오른쪽으로 이동
    public static void moveToRight (int r) {
        int temp = grid[r - 1][m - 1];

        for (int i = m - 1; i >= 1; i--) {
            grid[r - 1][i] = grid[r - 1][i - 1];
        }

        grid[r - 1][0] = temp;
    }

}