import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Main {
    // 0: D, 1: L, 2: U, 3: R (0<->2, 1<->3 대칭)
    static final int[] DX = {1, 0, -1, 0};
    static final int[] DY = {0, -1, 0, 1};

    static int n, k;

    static class Marble implements Comparable<Marble> {
        int x, y, dir, num, speed;

        Marble(int x, int y, int dir, int num, int speed) {
            this.x = x;
            this.y = y;
            this.dir = dir;
            this.num = num;
            this.speed = speed;
        }

        @Override
        public int compareTo(Marble other) {
            if (this.speed != other.speed) {
                return Integer.compare(other.speed, this.speed); // speed 내림차순
            }
            return Integer.compare(other.num, this.num);     // num 내림차순
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();
        int t = sc.nextInt();
        k = sc.nextInt();

        ArrayList<Marble> marbles = new ArrayList<>(m);

        for (int i = 0; i < m; i++) {
            int r = sc.nextInt() - 1;
            int c = sc.nextInt() - 1;
            int d = toDir(sc.next().charAt(0));
            int v = sc.nextInt();
    
            marbles.add(new Marble(r, c, d, i + 1, v));
        }

        while (t-- > 0) {
            marbles = simulate(marbles);
        }

        System.out.println(marbles.size());
    }

    private static ArrayList<Marble> simulate(ArrayList<Marble> marbles) {
        moveAll(marbles);
        return removeDuplicateMarbles(marbles);
    }

    private static void moveAll(ArrayList<Marble> marbles) {
        for (Marble marble : marbles) {
            for (int v = 0; v < marble.speed; v++) {
                int nx = marble.x + DX[marble.dir];
                int ny = marble.y + DY[marble.dir];

                 if (!inRange(nx, ny)) {
                    marble.dir = switchDir(marble.dir);

                    nx = marble.x + DX[marble.dir];
                    ny = marble.y + DY[marble.dir];
                }

                marble.x = nx;
                marble.y = ny;
                
            }
        }
    }

    // K개가 넘는 구슬이 같은 칸 -> 구슬의 속도가 빠를수록 우선 순위가 높음 -> 속도가 같으면 구슬의 번호가 더 큰 구슬이 우선순위가 높음
    private static ArrayList<Marble> removeDuplicateMarbles(ArrayList<Marble> marbles) {
        ArrayList<Marble>[][] cells = new ArrayList[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cells[i][j] = new ArrayList<>();
            }
        }

        for (Marble marble : marbles) {
            cells[marble.x][marble.y].add(marble);
        }

        ArrayList<Marble> survivors = new ArrayList<>(marbles.size());
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                ArrayList<Marble> cell = cells[i][j];
                if (cell.isEmpty())
                    continue;
                
                if (cell.size() > k) {
                    Collections.sort(cell);
                    for (int idx = 0; idx < k; idx++) {
                        survivors.add(cell.get(idx));
                    }
                }
                else {
                    survivors.addAll(cell);
                }
            }
        }

        return survivors;
    }



    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }

    private static int switchDir(int dir) {
        return dir ^ 2;
    }

    private static int toDir(char d) {
        switch (d) {
            case 'D':
                return 0;
            case 'L':
                return 1;
            case 'U':
                return 2;
            case 'R':
                return 3;
            default:
                throw new IllegalArgumentException("Unknown direction: " + d);
        }
    }
}