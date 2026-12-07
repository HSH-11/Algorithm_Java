import java.util.Scanner;

public class Main {

    static final int INT_MAX = Integer.MAX_VALUE;

    static int n;
    static char[] seats;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        seats = sc.next().toCharArray();
        
        // 1. 인접한 쌍들 중 가장 먼 1간의 쌍 찾기
        int maxDist = 0;
        int maxI = 0, maxJ = 0;

        for (int i = 0; i < n; i++) {
            if (seats[i] == '1') {
                for (int j = i + 1; j < n; j++) {
                    if (seats[j] == '1') {
                        // 1간의 쌍을 골랐을 때 두 좌석간의 거리가 지금까지의 최적의 답보다 더 좋으면 갱신
                        if (j - i > maxDist) {
                            maxDist = j - i;

                            maxJ = j;
                            maxI = i;
                        }

                        // 인접한 쌍을 찾았으니
                        break;
                    }
                }
            }
        }

        // 2. 최적의 위치에 1 놓기
        seats[(maxI + maxJ) / 2] = '1';

        // 3. 인접한 쌍들 중 가장 가까운 1간의 쌍 찾기
        int ans = INT_MAX;
        for (int i = 0; i < n; i++) {
            if (seats[i] == '1') {
                for (int j = i + 1; j < n; j++) {
                    if (seats[j] == '1') {
                        ans = Math.min(ans, j - i);

                        // 인접한 쌍을 찾았음
                        break;
                    }
                }
            }
        }

        System.out.print(ans);

    }
}