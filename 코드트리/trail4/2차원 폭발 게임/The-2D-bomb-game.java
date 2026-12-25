import java.util.Scanner;

public class Main {
    static int n, m, k;
    
    static int[][] grid;
    static int[][] nextGrid;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        k = sc.nextInt();

        grid = new int[n][n];
        nextGrid = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();

        for (int i = 0; i < k; i++) {
            drop();
            rotate();
            gravity(); // 회전된 방향 기준으로 중력 적
        }

        // 마지막 회전 이후 폭발 및 중력 반복
        drop();

        System.out.print(countBombs());
    }


    // 시계방향 90도 회전한다.
    public static void rotate() {
        
        // 90도 회전
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                nextGrid[i][j] = grid[n - j - 1][i];

        // nextGrid를 grid에 옮긴다
        copyGrid();
        
    }

    // nextGrid를 grid에 복사
    public static void copyGrid() {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = nextGrid[i][j];
            }
        }
    }

    // 폭발과 중력을 안정 상태까지 반복
    public static void drop() {
        
        while (true) {
            boolean exploded = explode();

            if (!exploded)
                break;
            
            gravity();
        }      
    }

    // 세로 방향으로 m개 이상 연속된 폭탄 제거
    public static boolean explode() {

        boolean exploded = false;
        
        for (int j = 0; j < n; j++) {

            int idx = 0;

            while (idx < n) {

                if (grid[idx][j] == 0) {
                    idx++;
                    continue;
                }

                int end = idx + 1;

                while (end < n && grid[idx][j] == grid[end][j]) {
                    end++;
                }

                if (end - idx >= m) {            
                    for (int i = idx; i < end; i++) {
                        grid[i][j] = 0;
                    }

                    exploded = true;
                }

                idx = end;
            }
        }

        return exploded;
    }

    // 폭탄을 아래쪽으로 이동
    public static void gravity() {

        // nextGrid 초기화
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                nextGrid[i][j] = 0;
            }
        }

        // 아래쪽부터 폭탄 채우기
        for (int j = 0; j < n; j++) {

            int write = n - 1;

            for (int i = n - 1; i >= 0; i--) {
                if (grid[i][j] != 0) {
                    nextGrid[write][j] = grid[i][j];
                    write--;
                }
            }
        }

        copyGrid();

    }


    // 남은 폭탄 개수 계산
    public static int countBombs() {

        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] != 0) {
                    count++;
                }
            }
        }

        return count;
    }
}