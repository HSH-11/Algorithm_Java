import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    // 0: D, 1: L, 2: U, 3: R (0 <-> 2, 1 <-> 3)
    static final int[] DX = {1, 0, -1, 0};
    static final int[] DY = {0, -1, 0, 1};

    static int N;
    static int[][] marbleCnt;

    private static class Marble {
        int x, y, dir;

        Marble(int x, int y, int dir) {
            this.x = x;
            this.y = y;
            this.dir = dir;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt(); // 테스트케이스 수

        while(T-- > 0) {
            N = sc.nextInt();
            int M = sc.nextInt();

            marbleCnt = new int[N][N];
            List<Marble> marbles = new ArrayList<>();

            for (int i = 0; i < M; i++) {
                int x = sc.nextInt() - 1;
                int y = sc.nextInt() - 1;
                int dir = toDir(sc.next().charAt(0));
                marbles.add(new Marble(x, y, dir));
            }

            // 언제까지 게임을 진행해야하는가? -> 각 구슬의 처음 시작 상태로 돌아오는 시간
            int steps = 2 * N;
            for (int step = 0; step < steps; step++) {
                marbles = simulateStep(marbles);
            }
            
            System.out.println(marbles.size());
        }
    }

    private static List<Marble> simulateStep(List<Marble> marbles) {
        moveAll(marbles);
        return removeDuplicateMarbles(marbles);
    }

    private static void moveAll(List<Marble> marbles) {
        for (Marble marble : marbles) {
            int nx = marble.x + DX[marble.dir];
            int ny = marble.y + DY[marble.dir];

            if (!inRange(nx, ny)) {
                marble.dir = switchDir(marble.dir);
            } else {
                marble.x = nx;
                marble.y = ny;
            }
        }
    }

    private static List<Marble> removeDuplicateMarbles(List<Marble> marbles) {
        // 이동한 구슬의 위치의 구슬 개수 증가
        for (Marble marble : marbles) {
            marbleCnt[marble.x][marble.y]++;
        }

        List<Marble> survivors = new ArrayList<>();
        for (Marble marble : marbles) {
            if (marbleCnt[marble.x][marble.y] == 1) {
                survivors.add(marble);
            }
        }

        // 다음 턴을 위해 사용한 좌표만 원상복구
        for (Marble marble : marbles) {
            marbleCnt[marble.x][marble.y]--;
        }

        return survivors;
    }

    private static int switchDir(int dir) {
        return dir ^ 2;
    }


    private static int toDir(char d) {
        switch (d) {
            case 'D' :
                return 0;
            case 'L' : 
                return 1;
            case 'U' :
                return 2;
            case 'R' :
                return 3;
            default:
                throw new IllegalArgumentException("Unknown direction: " + d);
        }
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < N && 0 <= y && y < N;
    }
}