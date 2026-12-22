import java.util.Scanner;
public class Main {
    static int[] dx = {-1, -1, 1, 1};
    static int[] dy = {1, -1, -1, 1};

    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
       
        int ans = 0;

        // 일단 이동 횟수 1 == 3 && 2 == 4
        // 그렇다면 이동 횟수의 범위는 2와 4가 제일 짧을때 1과 3이 제일 김 n - 1이 최대 이동 횟수
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                for (int i = 1; i < n; i++) { // 1과 3번 방향 길이
                    for (int j = 1; j < n; j++) { // 2와 4번 방향 길이
                        int sum = 0;
                        int x = r;
                        int y = c;
                        
                        boolean isPossible = true;
                        // 1번 방향 이동
                        for (int k = 0; k < i; k++) {
                            if (!inRange(x + dx[0], y + dy[0])) {
                                isPossible = false;
                                break;
                            }
                            x += dx[0];
                            y += dy[0];
                            sum += grid[x][y];
                        }

                        if (!isPossible)
                            break;

                        // 2번 방향
                        for (int k = 0; k < j; k++) {
                            if (!inRange(x + dx[1], y + dy[1])) {
                                isPossible = false;
                                break;
                            }
                            x += dx[1];
                            y += dy[1];
                            sum += grid[x][y];
                        }

                        if (!isPossible)
                            break;

                         // 3번 방향
                        for (int k = 0; k < i; k++) {
                            if (!inRange(x + dx[2], y + dy[2])) {
                                isPossible = false;
                                break;
                            }
                            x += dx[2];
                            y += dy[2];
                            sum += grid[x][y];
                        }

                        if (!isPossible)
                            break;
                        
                        // 4번 방향
                        for (int k = 0; k < j; k++) {
                            if (!inRange(x + dx[3], y + dy[3])) {
                                isPossible = false;
                                break;
                            }
                            x += dx[3];
                            y += dy[3];
                            sum += grid[x][y];
                        }

                        if (!isPossible)
                            break;
                        
                        ans = Math.max(ans, sum);
                        // System.out.println(r + " " + c + " " + i + " " + j);
                    }
                }
            }
        }
        
        System.out.print(ans);

    }

    private static boolean inRange(int x, int y) {
        return (x >= 0 && x < n && y >= 0 && y < n);
    }
}