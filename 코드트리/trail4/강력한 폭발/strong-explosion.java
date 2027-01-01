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
    static ArrayList<Integer> curr = new ArrayList<>();
    static HashSet<String> explodeCells;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (sc.nextInt() == 1)
                    bombs.add(new int[] {i, j});
            }
        }


        dfs(0);
        
        System.out.print(answer);
    }

    private static void dfs(int cnt) {
        if (cnt == bombs.size()) {
            // 폭발 
            answer = Math.max(answer, explode());
            return;            
        }

        for (int d = 0; d < 3; d++) {
            curr.add(d);
            dfs(cnt + 1);
            curr.remove(curr.size() - 1);
        }
    }

    private static int explode() {
        explodeCells = new HashSet<>();

        for (int i = 0; i < bombs.size(); i++) {
            int[] pos = bombs.get(i);
            int x = pos[0];
            int y = pos[1];

            explodeCells.add(x + "," + y);

            int type = curr.get(i);

            for (int d = 0; d < 4; d++) {
                int nx = x + dx[type][d];
                int ny = y + dy[type][d];

                if (!inRange(nx, ny))
                    continue;
                
                explodeCells.add(nx + "," + ny);
            }
        }

        return explodeCells.size();
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}