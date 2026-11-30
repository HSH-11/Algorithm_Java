import java.util.Scanner;
public class Main {

    // 좌상, 상, 우상, 좌, 우, 좌하, 하, 우하  
    static int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] arr = new char[n][m];

        for (int i = 0; i < n; i++) {
            String str = sc.next();
            for (int j = 0; j < m; j++) {
                arr[i][j] = str.charAt(j);
            }
        }
        
        int ans = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (arr[i][j] != 'L') continue;

                for (int d = 0; d < 8; d++) {
                    int nx1 = i + dx[d];
                    int ny1 = j + dy[d];

                    int nx2 = i + dx[d] * 2;
                    int ny2 = j + dy[d] * 2;

                    if (nx2 < 0 || nx2 >= n || ny2 < 0 || ny2 >= m) {
                        continue;
                    }

                    if (arr[nx1][ny1] == 'E' && arr[nx2][ny2] == 'E') {
                        ans++;
                    }

                }
            }
        }

        System.out.print(ans);
    }
}