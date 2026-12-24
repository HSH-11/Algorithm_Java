import java.util.Scanner;
public class Main {

    static int n, m;
    static int[][] building;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        m = sc.nextInt();

        int q = sc.nextInt();
        
        building = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++)
            for (int j = 1; j <= m; j++)
                building[i][j] = sc.nextInt();

        int[][] queries = new int[q][4];
        for (int i = 0; i < q; i++)
            for (int j = 0; j < 4; j++)
                queries[i][j] = sc.nextInt();


        for (int i = 0; i < q; i++) {

            // 바람에 따른 이동
            shift(queries[i][0], queries[i][1], queries[i][2], queries[i][3]);

            // 평균값 변화
            average(queries[i][0], queries[i][1], queries[i][2], queries[i][3]);

        }

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                sb.append(building[i][j]).append(" ");
            }
            sb.append("\n");
        }

        System.out.print(sb);
    
    }

    public static void average(int r1, int c1, int r2, int c2) {
        int[][] temp = new int[n + 1][m + 1];

        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, 1, 0, -1};

        // temp 배열에 평균 계산한 값 저장
        for (int i = r1; i <= r2; i++) {
            for (int j = c1; j <= c2; j++) {
                int cnt = 1;
                int sum = building[i][j];
                
                for (int d = 0; d < 4; d++) {
                    int cx = i + dx[d];
                    int cy = j + dy[d];

                    // 경계 조사
                    if (cx <= 0 || cx > n || cy <= 0 || cy > m)
                        continue;
                    
                    sum += building[cx][cy];
                    cnt++;
                }

                temp[i][j] = sum / cnt;
            }
        }

        // temp 배열의 계산한 값을 원본에 반영
        for (int i = r1; i <= r2; i++) {
            for (int j = c1; j <= c2; j++) {
                building[i][j] = temp[i][j];
            }
        }
    } 

    public static void shift(int r1, int c1, int r2, int c2) {

        int h = r2 - r1;
        int w = c2 - c1;

        int[] dist = {w, h, w, h};

        // 시계방향
        int[] dx = {0, 1, 0, -1};
        int[] dy = {1, 0, -1, 0};

        int len = (w + 1) * 2 + (h - 1) * 2;
        int[] temp = new int[len];

        // 회전할 테두리 좌표 저장
        int[] rows = new int[len];
        int[] cols = new int[len];

        int x = r1;
        int y = c1;
        int idx = 0;

        // 테두리 순회
        for (int d = 0; d < 4; d++) {
            for (int i = 0; i < dist[d]; i++) {

                rows[idx] = x;
                cols[idx] = y;
                temp[idx] = building[x][y];

                idx++;

                x += dx[d];
                y += dy[d];
            }
        }

        // 회전에 따른 값 이동
        for (int i = 0; i < len; i++)
            building[rows[i]][cols[i]] = temp[(i - 1 + len) % len]; 
        
    }
}