import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        char[] seats = sc.next().toCharArray();

        int existingMin = Integer.MAX_VALUE;

        // 1. 기존 사람들 사이의 최소 거리
        for (int i = 0; i < n; i++) {
            if (seats[i] == '0') continue;

            for (int j = i + 1; j < n; j++) {
                if (seats[j] == '1') {
                    existingMin = Math.min(existingMin, j - i);
                    break;
                }
            }
        }

        int ans = 0;

        // 2. 모든 빈 좌석에 새로운 사람 배치
        for (int i = 0; i < n; i++) {
            if (seats[i] == '1') continue;

            int newMin = Integer.MAX_VALUE;

            // 새로 배치한 사람과 기존 사람 사이의 최소 거리
            for (int j = 0; j < n; j++) {
                if (seats[j] == '1') {
                    newMin = Math.min(newMin, Math.abs(i - j));
                }
            }

            // 기존 최소 거리와 새로운 최소 거리 비교
            int result = Math.min(existingMin, newMin);

            ans = Math.max(ans, result);
        }

        System.out.println(ans);
    }
}
