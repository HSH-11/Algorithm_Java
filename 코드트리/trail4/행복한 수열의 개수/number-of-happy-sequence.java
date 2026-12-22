import java.util.Scanner;
  
public class Main {

    static int n, m;
    static int[][] grid;

    static int[] seq = new int[100];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        n = sc.nextInt();
        m = sc.nextInt();
        grid = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        
        
        int numHappy = 0;

        // 가로로 행복한 수열의 수 카운트
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) 
                seq[j] = grid[i][j];

            if (isHappySequence())
                numHappy++; 
        }

        // 세로로 행복한 수열의 수 카운트
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < n; i++) 
                seq[i] = grid[i][j];

            if (isHappySequence())
                numHappy++; 
        }

        System.out.print(numHappy);
        
    }

    public static boolean isHappySequence() {
        // 주어진 seq가 행복한 수열인지 판단
        int consecutiveCount = 1, maxCcnt = 1;
        for (int i = 1; i < n; i++) {
            if (seq[i - 1] == seq[i])
                consecutiveCount++;
            else
                consecutiveCount = 1;
            
            maxCcnt = Math.max(maxCcnt, consecutiveCount);
        }

        // 최대로 연속한 횟수가 m이상이면 true를 반환
        return maxCcnt >= m;
    }
}