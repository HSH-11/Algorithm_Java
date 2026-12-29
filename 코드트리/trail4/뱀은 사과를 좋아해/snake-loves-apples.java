import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
public class Main {
    // 0: U, 1: D, 2: R, 3: L
    private static final int[] DX = {-1, 1, 0, 0};
    private static final int[] DY = {0, 0, 1, -1};

    private static int n;
    private static int elapsed;
    private static int[][] grid;
    private static Deque<int[]> snake = new ArrayDeque<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();

        grid = new int[n][n];
        snake.addFirst(new int[]{0, 0});

        for (int i = 0; i < m; i++) {
            int x = sc.nextInt() - 1;
            int y = sc.nextInt() - 1;
            grid[x][y] = 1; // 사
        }

        for (int i = 0; i < k; i++) {
            int dir = toDir(sc.next().charAt(0));
            int steps = sc.nextInt();

            for (int j = 0; j < steps; j++) {
                elapsed++;
                if (!step(dir)) {
                    System.out.print(elapsed);
                    return;
                }
            }
        }

        System.out.print(elapsed);
    }

    
    private static boolean step(int dir) {
        int[] head = snake.peekFirst();
        int nx = head[0] + DX[dir];
        int ny = head[1] + DY[dir];

        if (!inRange(nx, ny)) {
            return false;
        }

        boolean hasApple = grid[nx][ny] == 1;
        if (hasApple) {
            grid[nx][ny] = 0;
        } else {
            snake.pollLast();
        }

        if (isOverlapped(nx, ny)) {
            return false;
        }

        snake.addFirst(new int[]{nx, ny});
        return true;
    }

    private static boolean isOverlapped(int x, int y) {
        for (int[] pos : snake) {
            if (pos[0] == x && pos[1] == y) {
                return true;
            }
        }
        return false;
    }
    
    private static int toDir(char d) {
        switch (d) {
            case 'U':
                return 0;
            case 'D':
                return 1;
            case 'R':
                return 2;
            case 'L':
                return 3;
            default:
                throw new IllegalArgumentException("Unknown direction: " + d);
        }
    }

    private static boolean inRange(int r, int c) {
        return 0 <= r && r < n && 0 <= c && c < n;
    }
}