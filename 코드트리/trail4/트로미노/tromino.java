import java.util.Scanner;


public class Main {
    static int n, m;
    static int[][] grid;
    static int[][][] blocks = {
        { {1, 0}, {1, 1} },
        { {1, 1}, {1, 0} },
        { {1, 1}, {0, 1} },
        { {0, 1}, {1, 1} },
        { {1, 1, 1} },
        { {1}, {1}, {1} }
    };


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        int maxScore = 0;
        
        // 격자의 모든 칸을 블록의 좌상단 기준으로 순회
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {

                // 6가지 블록 대입
                for (int[][] block : blocks) {
                    int score = calculateScore(r, c, block);
                    maxScore = Math.max(maxScore, score);
                }
            }
        }

        System.out.print(maxScore);

    }

    private static int calculateScore (int startR, int startC, int[][] block) {
        int blockH = block.length;
        int blockW = block[0].length;

        // 경계 검사
        if (startR + blockH > n || startC + blockW > m)
            return 0;
        
        int sum = 0;

        for (int i = 0; i < blockH; i++) {
            for (int j = 0; j < blockW; j++) {
                if (block[i][j] == 1)
                   sum += grid[startR + i][startC + j];
            }
        }

        return sum;
    }
}