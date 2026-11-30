import java.util.Scanner;

public class Main {

    static final int N = 19;
    static int[][] arr;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        arr = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int color = 0;
        int x = 0;
        int y = 0;

        boolean isFind = false;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                int target = arr[i][j];
                
                if (target == 0) continue;

                // 가로
                if (horizontal(i, j, target)) {
                    x = i + 1;
                    y = j + 1;
                    color = target;
                    isFind = true;
                    break;
                }
                // 세로
                else if (vertical(i, j, target)) {
                    x = i + 1;
                    y = j + 1;
                    color = target;
                    isFind = true;
                    break;
                }
                // 대각선
                else if (diagonal(i, j, target)) {
                    x = i + 1;
                    y = j + 1;
                    color = target;
                    isFind = true;
                    break;
                }
            }

            if (isFind) break;

        }

        if (color == 0) {
            System.out.print(0);
        }
        else {
            System.out.println(color);
            System.out.println(x + " " + y);
        }
        
    }

    public static boolean horizontal (int r, int c, int target) {
        if (c - 2 < 0 || N <= c + 2) return false;

        return ((arr[r][c-2] == target) && (arr[r][c-1] == target) && (arr[r][c] == target) && (arr[r][c+1] == target) && (arr[r][c+2] == target)); 
    }

    public static boolean vertical (int r, int c, int target) {
        if (r - 2 < 0 || N <= r + 2) return false;

        return ((arr[r-2][c] == target) && (arr[r-1][c] == target) && (arr[r][c] == target) && (arr[r+1][c] == target) && (arr[r+2][c] == target));
    }

    public static boolean diagonal(int r, int c, int target) {
    if (r - 2 >= 0 && r + 2 < N &&
        c - 2 >= 0 && c + 2 < N) {

        // 왼쪽 위 -> 오른쪽 아래
        if (arr[r-2][c-2] == target &&
            arr[r-1][c-1] == target &&
            arr[r][c] == target &&
            arr[r+1][c+1] == target &&
            arr[r+2][c+2] == target) {
            return true;
        }

        // 오른쪽 위 -> 왼쪽 아래
        if (arr[r-2][c+2] == target &&
            arr[r-1][c+1] == target &&
            arr[r][c] == target &&
            arr[r+1][c-1] == target &&
            arr[r+2][c-2] == target) {
            return true;
        }
    }

    return false;
}
}