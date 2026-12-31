import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

class Marble {
    int x, y;
    int weight, dir, num;

    Marble(int x, int y, int weight, int dir, int num) {
        this.x = x;
        this.y = y;
        this.weight = weight;
        this.dir = dir;
        this.num = num;
    }
}

public class Main {

    // U, R, D, L (0<->2, 1<->3)
    static final int[] dx = {-1, 0, 1, 0};
    static final int[] dy = {0, 1, 0, -1};

    static int n;
    static ArrayList<Marble> marbles = new ArrayList<>();
    static ArrayList<Marble>[][] collisions;

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int t = Integer.parseInt(st.nextToken());

        collisions = (ArrayList<Marble>[][]) new ArrayList[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                collisions[i][j] = new ArrayList<>();
            }
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken()) - 1;
            int c = Integer.parseInt(st.nextToken()) - 1;
            int d = toDir(st.nextToken().charAt(0));
            int w = Integer.parseInt(st.nextToken());

            marbles.add(new Marble(r, c, w, d, i + 1));
        }

        while (t-- > 0) {
            simulate();
        }

        int maxWeight = 0;
        for (Marble m : marbles) {
            if (m.weight > maxWeight) {
                maxWeight = m.weight;
            }
        }

        System.out.println(marbles.size() + " " + maxWeight);
    }

    private static void simulate() {
        moveAll();
        resolveCollisions();
    }

    private static void moveAll() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                collisions[i][j].clear();
            }
        }

        for (Marble m : marbles) {
            int nx = m.x + dx[m.dir];
            int ny = m.y + dy[m.dir];

            if (!inRange(nx, ny)) {
                m.dir = switchDir(m.dir);
            } else {
                m.x = nx;
                m.y = ny;
            }

            collisions[m.x][m.y].add(m);
        }
    }

    private static void resolveCollisions() {
        ArrayList<Marble> nextMarbles = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ArrayList<Marble> cell = collisions[i][j];
                int size = cell.size();
                if (size == 0) continue;

                if (size >= 2) {
                    int sumOfWeight = 0;
                    int bestDir = -1;
                    int bestNum = -1;

                    for (int k = 0; k < size; k++) {
                        Marble m = cell.get(k);
                        sumOfWeight += m.weight;
                        if (m.num > bestNum) {
                            bestNum = m.num;
                            bestDir = m.dir;
                        }
                    }

                    nextMarbles.add(new Marble(i, j, sumOfWeight, bestDir, bestNum));
                } else {
                    Marble single = cell.get(0);
                    single.x = i;
                    single.y = j;
                    nextMarbles.add(single);
                }
            }
        }

        marbles = nextMarbles;
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }

    private static int switchDir(int d) {
        return d ^ 2;
    }

    private static int toDir(char d) {
        switch (d) {
            case 'U': return 0;
            case 'R': return 1;
            case 'D': return 2;
            case 'L': return 3;
            default: return -1;
        }
    }
}