import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    static final int[] dx = {-1, -1, 0, 1, 1, 1, 0, -1};
    static final int[] dy = {0, 1, 1, 1, 0, -1, -1, -1};

    static int n;
    static List<Integer>[][] grid;
    static int[] posX, posY;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();

        grid = new ArrayList[n][n];
        // 이동할 정수를 매번 N^2 스캔하지 않고 현재 어느 칸에 있는지 O(1)에 찾기
        posX = new int[n * n + 1];
        posY = new int[n * n + 1];


        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = new ArrayList<>();
                int val = sc.nextInt();
                grid[i][j].add(val);
                posX[val] = i;
                posY[val] = j;
            }
        }

        for (int step = 0; step < m; step++) {
            int target = sc.nextInt();
            moveNumber(target);
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                List<Integer> cell = grid[i][j];
                if (cell.isEmpty()) {
                    System.out.println("None");
                } else {
                    for (int k = cell.size() - 1; k >= 0; k--) {
                        System.out.print(cell.get(k) + " ");
                    }
                    System.out.println();
                }
            }
        }

    }

    private static void moveNumber(int target) {
        int x = posX[target];
        int y = posY[target];

        // 타겟 넘버의 위치에 있는 정수값들
        List<Integer> curr = grid[x][y];

        int maxVal = 0;
        int nx = -1, ny = -1;

        for (int d = 0; d < 8; d++) {
            int tx = x + dx[d];
            int ty = y + dy[d];

            if (!inRange(tx, ty))
                continue;
            
            for (int v : grid[tx][ty]) {
                if (v > maxVal) {
                    maxVal = v;
                    nx = tx;
                    ny = ty;
                }
            }
        }

        // 인접 8방향에 정수가 없으면 이동하지 않음
        if (nx == -1)
            return;
        
        int idx = curr.indexOf(target);
        List<Integer> moving = new ArrayList<>(curr.subList(idx, curr.size()));
        
        // 아래 깔린 정수들은 남기고 이동할 구간만 제거
        curr.subList(idx, curr.size()).clear();

        // 목적지 스택 위에 순서대로 추가
        grid[nx][ny].addAll(moving);

        // 함께 이동한 정수들의 좌표 갱신
        for (int v : moving) {
            posX[v] = nx;
            posY[v] = ny;
        }
    }

    private static boolean inRange(int x, int y) {
        return 0 <= x && x < n && 0 <= y && y < n;
    }
}