import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
public class Main {
    static int[][] grid;
    static int n;
    static int T;
    static Deque<int[]> dq;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();

        grid = new int[n][n];
        dq = new ArrayDeque<>();
        T = 0;
        dq.addFirst(new int[]{0, 0});

        for (int i = 0; i < m; i++) {
            int x = sc.nextInt() - 1;
            int y = sc.nextInt() - 1;
            // 사과 표시(1)
            grid[x][y] = 1;
        }

        for (int i = 0; i < k; i++) {
            char d = sc.next().charAt(0);
            int p = sc.nextInt();

            for (int j = 0; j < p; j++) {
                if (!simulate(d)) {
                    System.out.print(T);
                    return;
                }
            }
        }

        System.out.print(T);
    }

    // 머리와 꼬리를 따로 관리?
    public static boolean simulate(char d) {
        int dir = 0;

        if (d == 'U')
            dir = 0;
        else if (d == 'D')
            dir = 1;
        else if (d == 'R')
            dir = 2;
        else
            dir = 3;
        
        // 이동
        boolean canMove = move(dir);
        T++;

        if (!canMove)
            return false;
        
    
        return true;
    }

    public static boolean move(int dir) {
        // U D R L
        int[] dx = {-1, 1, 0, 0}; 
        int[] dy = {0, 0, 1, -1};

        int[] head = dq.peekFirst();
        int headX = head[0];
        int headY = head[1];

        int nx = headX + dx[dir];
        int ny = headY + dy[dir];

        // 격자를 벗어나는 경우 종료
        if (!inRange(nx, ny))
            return false;
    
        // 해당 자리에 사과가 있는지 파악
        if (grid[nx][ny] == 1) {
            // 꼬리 삭제 X
            // 머리 갱신
            dq.addFirst(new int[]{nx, ny});
            grid[nx][ny] = 0;
        }
        else {
            // 꼬리 삭제 O
            if (dq.size() == 1) {
                dq.pollLast();
            }
            else {
                dq.pollLast();
                if (isOverlapped(nx, ny))
                    return false;
            }

            dq.addFirst(new int[]{nx, ny});
        }

        return true;
    }

    public static boolean isOverlapped(int hx, int hy) {
        for (int[] pos : dq) {
            if (pos[0] == hx && pos[1] == hy)
                return true;
        }

        return false;

    }

    
    public static boolean inRange(int r, int c) {
        return 0 <= r && r < n && 0 <= c && c < n;
    }
}