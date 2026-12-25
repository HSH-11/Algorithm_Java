import java.util.Scanner;

public class Main {
    static int n, m, k;
    
    static int[][] grid;
    static int[][] nextGrid;

    static int[] numbers;
    static int[] temp;

    static int size;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        k = sc.nextInt();

        grid = new int[n][n];
        nextGrid = new int[n][n];

        numbers = new int[n];
        temp = new int[n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        
        // 최초 폭발 처리
        simulate();

        // K번 회전 및 폭발 처리
        for (int i = 0; i < k; i++) {
            rotate();
            simulate();
        }

        System.out.print(countBombs());
    }


    // 전체 열에 대해 폭발 시뮬레이션
    public static void simulate() {

        for (int col = 0; col < n; col++) {

            copyColumn(col);

            explode();

            copyResult(col);
        }
    }

    // 특정 열을 1차원 배열로 복사
    public static void copyColumn(int col) {

        size = 0;

        for (int i = 0; i < n; i++) {
            if (grid[i][col] != 0) {
                numbers[size++] = grid[i][col];
            }
        }
    }

    // 시계방향 90도 회전한다.
    public static void rotate() {
        
        // 90도 회전
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                nextGrid[i][j] = grid[n - j - 1][i];

       // 회전 결과 복사
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = nextGrid[i][j];
            }
        }       
    }

    // 연속된 폭탄 폭발
    public static void explode() {

        boolean exploded;

        do {
            exploded = false;

            int write = 0;
            int read = 0;

            while (read < size) {

                int end = read + 1;

                // 같은 숫자가 연속되는 구간 탐색
                while (end < size &&
                       numbers[read] == numbers[end]) {
                    end++;
                }

                // M개 이상이면 제거
                if (end - read >= m) {
                    exploded = true;
                } else {
                    // 폭발하지 않은 숫자만 temp에 저장
                    for (int i = read; i < end; i++) {
                        temp[write++] = numbers[i];
                    }
                }

                read = end;
            }

            // 생존한 폭탄 복사
            size = write;

            for (int i = 0; i < size; i++) {
                numbers[i] = temp[i];
            }

        } while (exploded);
    }

    // 폭발 결과를 원본 격자에 반영
    // 아래쪽부터 채우기
    public static void copyResult(int col) {

        int idx = size - 1;

        for (int i = n - 1; i >= 0; i--) {

            if (idx >= 0) {
                grid[i][col] = numbers[idx--];
            } else {
                grid[i][col] = 0;
            }
        }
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