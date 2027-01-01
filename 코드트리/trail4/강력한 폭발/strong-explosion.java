import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
public class Main {
    static int n;
    static int[][] dx = {
        {-2, -1, 1, 2}, {-1, 0, 1, 0}, {-1, 1, 1, -1}
    };
    static int[][] dy = {
        {0, 0, 0, 0}, {0, 1, 0, -1}, {1, 1, -1, -1}
    };

    static int[] choose;
    static int answer = 0;

    static ArrayList<int[]> bombs = new ArrayList<>();
    static int[] chosen;
    static boolean[][] bombed;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (sc.nextInt() == 1)
                    bombs.add(new int[] {i, j});
            }
        }

        chosen = new int[bombs.size()];
        bombed = new boolean[n][n];

        dfs(0);        
        System.out.print(answer);
    }

    private static void dfs(int cnt) {
        if (cnt == bombs.size()) {
            answer = Math.max(answer, explode());
            return;            
        }

        for (int d = 0; d < 3; d++) {
            chosen[cnt] = d;
            dfs(cnt + 1);
        }
    }

    private static int explode() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                bombed[i][j] = false;
            }
        }

        int count = 0;

        for (int i = 0; i < bombs.size(); i++) {
            int x = bombs.get(i)[0];
            int y = bombs.get(i)[1];
            int type = chosen[i];

            if (!bombed[x][y]) {
                bombed[x][y] = true;
                count++;
            }

            for (int d = 0; d < 4; d++) {
                int nx = x + dx[type][d];
                int ny = y + dy[type][d];

                if (!inRange(nx, ny) || bombed[nx][ny] == true)
                    continue;
                
                bombed[nx][ny] = true;
                count++;
            }
        }

        return count;
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}