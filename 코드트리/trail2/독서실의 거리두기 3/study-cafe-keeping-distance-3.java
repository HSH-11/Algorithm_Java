import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        String seats = sc.next();
        
        int existingMin = Integer.MAX_VALUE;

        // 기존 사람들 사이의 최소 거리 구하기
        for (int i = 0; i < N; i++) {
            if (seats.charAt(i) == '0') continue;

            for (int j = i + 1; j < N; j++) {
                if (seats.charAt(j) == '1') {
                    existingMin = Math.min(existingMin, j - i);
                    break;
                }
            }
        }

        int ans = 0;

        // 새로운 사람을 앉힐 위치 탐색
        for (int i = 0; i < N; i++) {
            if (seats.charAt(i) == '1') continue;

            int minDist = Integer.MAX_VALUE;

            for (int j = 0; j < N; j++) {
                if (seats.charAt(j) == '1') {
                    minDist = Math.min(minDist, Math.abs(i - j));
                }
            }

            // 기존 사람들의 최소 거리와 비교
            int result = Math.min(existingMin, minDist);

            // 최댓값 갱신
            ans = Math.max(ans, result);
        }        

        System.out.print(ans);
        
    }
}