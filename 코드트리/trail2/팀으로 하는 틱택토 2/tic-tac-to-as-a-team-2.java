import java.util.Scanner;
public class Main {

    static String[] board = new String[3];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        for (int i = 0; i < 3; i++) {
            board[i] = sc.next();
        }

        int ans = 0;

        for (int p = 1; p <= 9; p++) {
            for (int q = p + 1; q <= 9; q++) {

                boolean win = false;

                // 가로 3줄 검사
                for (int i = 0; i < 3; i++) {
                    if (check(board[i].charAt(0), board[i].charAt(1), board[i].charAt(2), p, q)) {
                        win = true;
                    }
                }

                // 세로 3줄 검사
                for (int j = 0; j < 3; j++) {
                    if (check(board[0].charAt(j), board[1].charAt(j), board[2].charAt(j), p, q)) {
                        win = true;
                    }
                }

                // 대각선 검사
                if (check(board[0].charAt(0), board[1].charAt(1), board[2].charAt(2), p, q)) {
                    win = true;
                }

                if (check(board[0].charAt(2), board[1].charAt(1), board[2].charAt(0), p, q)) {
                    win = true;
                }

                if (win) ans++;

            }
        }

        System.out.print(ans);
        
    }

    public static boolean check(char a, char b, char c, int p, int q) {
        boolean hasP = false;
        boolean hasQ = false;

        int[] arr = {a - '0', b - '0', c - '0'};

        for (int num : arr) {
            if (num == p) {
                hasP = true;
            }
            else if (num == q) {
                hasQ = true;
            }
            else {
                return false;
            }
        }

        return hasP && hasQ;
    }
}