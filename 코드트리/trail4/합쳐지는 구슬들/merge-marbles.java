import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    // U, R, D, L (반대 방향: 0<->2, 1<->3)
    static final int[] DX = {-1, 0, 1, 0};
    static final int[] DY = {0, 1, 0, -1};

    static int n, m, t;
    static Marble[][] grid;
    static Marble[][] nextGrid;

    static class Marble {
        int num;    // 0이면 빈 칸
        int weight;
        int dir;

        Marble(int num, int weight, int dir) {
            this.num = num;
            this.weight = weight;
            this.dir = dir;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        t = Integer.parseInt(st.nextToken());

        grid = new Marble[n][n];
        nextGrid = new Marble[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = new Marble(0, 0, 0);
                nextGrid[i][j] = new Marble(0, 0, 0);
            }
        }

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken()) - 1;
            int c = Integer.parseInt(st.nextToken()) - 1;
            int dir = toDir(st.nextToken().charAt(0));
            int weight = Integer.parseInt(st.nextToken());

            grid[r][c] = new Marble(i + 1, weight, dir);
        }

        while (t-- > 0) {
            simulate();
        }

        int count = 0;
        int maxWeight = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Marble cur = grid[i][j];
                if (cur.num != 0) {
                    count++;
                    if (cur.weight > maxWeight) {
                        maxWeight = cur.weight;
                    }
                }
            }
        }

        System.out.println(count + " " + maxWeight);
    }

    private static void simulate() {
        // 1. nextGrid 초기화
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                nextGrid[i][j].num = 0;
                nextGrid[i][j].weight = 0;
                nextGrid[i][j].dir = 0;
            }
        }

        // 2. 모든 구슬 이동 및 병합
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                Marble cur = grid[i][j];
                if (cur.num == 0) {
                    continue;
                }

                int nx = i + DX[cur.dir];
                int ny = j + DY[cur.dir];
                int nextDir = cur.dir;

                if (!inRange(nx, ny)) {
                    nextDir = cur.dir ^ 2;
                    nx = i;
                    ny = j;
                }

                updateNextGrid(nx, ny, cur.num, cur.weight, nextDir);
            }
        }

        // 3. grid와 nextGrid 스왑 (복사 비용 절감)
        Marble[][] temp = grid;
        grid = nextGrid;
        nextGrid = temp;
    }

    private static void updateNextGrid(int x, int y, int newNum, int newWeight, int newDir) {
        Marble target = nextGrid[x][y];
        if (target.num == 0) {
            target.num = newNum;
            target.weight = newWeight;
            target.dir = newDir;
            return;
        }

        target.weight += newWeight;
        if (newNum > target.num) {
            target.num = newNum;
            target.dir = newDir;
        }
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }

    private static int toDir(char d) {
        switch (d) {
            case 'U': return 0;
            case 'R': return 1;
            case 'D': return 2;
            case 'L': return 3;
            default: throw new IllegalArgumentException("Unknown direction: " + d);
        }
    }
}