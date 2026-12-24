import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.StringTokenizer;
public class Main {

    static int n, m, q;
    static int[][] building;
    static int[][] tempArr;

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    static StringTokenizer st;

    public static int nextInt() throws IOException {
        while (st == null || !st.hasMoreTokens())
            st = new StringTokenizer(br.readLine());

        return Integer.parseInt(st.nextToken());
    }

    public static void main(String[] args) throws IOException {
        
        n = nextInt();
        m = nextInt();
        q = nextInt();

        building = new int[n + 1][m + 1];
        tempArr = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                building[i][j] = nextInt();
            }
        }

        // 쿼리 입력 및 실행
        while (q-- > 0) {

            int r1 = nextInt();
            int c1 = nextInt();
            int r2 = nextInt();
            int c2 = nextInt();

            // 테두리 회전
            shift(r1, c1, r2, c2);

            // 평균값 갱신
            average(r1, c1, r2, c2);
        }

        // 출력
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                sb.append(building[i][j]).append(" ");
            }
            sb.append("\n");
        }

        System.out.print(sb);
    
    }

    // 자신과 상하좌우의 평균 계산
    public static int getAverage(int x, int y) {

        int[] dx = {0, -1, 1, 0, 0};
        int[] dy = {0, 0, 0, -1, 1};

        int sum = 0;
        int cnt = 0;

        for (int d = 0; d < 5; d++) {

            int nx = x + dx[d];
            int ny = y + dy[d];

            if (!inRange(nx, ny))
                continue;
            
            sum += building[nx][ny];
            cnt++;
        }
        
        return sum / cnt;
    }

    // 직사각형 내부 평균값 갱신 (동시 갱신으로 임시 배열 사용)
    public static void average(int r1, int c1, int r2, int c2) {

        // Step 1. 평균값 계산
        for (int i = r1; i <= r2; i++) {
            for (int j = c1; j <= c2; j++) {
                tempArr[i][j] = getAverage(i, j);
            }
        }

        // Step 2. 원본 배열에 반영
        for (int i = r1; i <= r2; i++) {
            for (int j = c1; j <= c2; j++) {
                building[i][j] = tempArr[i][j];
            }
        }
    }


    // 직사각형 테두리 시계 방향 회전 (in-place)
    public static void shift(int r1, int c1, int r2, int c2) {

        int temp = building[r1][c1];

        // 왼쪽 열 위로 이동
        for (int i = r1; i < r2; i++) {
            building[i][c1] = building[i + 1][c1];
        }

        // 아래 행 왼쪽으로 이동
        for (int j = c1; j < c2; j++) {
            building[r2][j] = building[r2][j + 1]; 
        }

        // 오른쪽 열 아래로 이동
        for (int i = r2; i > r1; i--) {
            building[i][c2] = building[i - 1][c2];
        }

        // 위쪽 행 오른쪽으로 이동
        for (int j = c2; j > c1; j--) {
            building[r1][j] = building[r1][j - 1];;
        }

        building[r1][c1 + 1] = temp;
        
    }

    public static boolean inRange(int x, int y) {
        return x >= 1 && x <= n && y >= 1 && y <= m;
    }
}