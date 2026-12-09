import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int odd = 0;
        int even = 0;

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        int ans = 0;

        // 가능한 묶음 개수를 모두 확인
        for (int k = 1; k <= n; k++) {

            // 짝수 합 묶음과 홀수 합 묶음 개수
            int evenGroups = (k + 1) / 2;
            int oddGroups = k / 2;

            // 홀수 합 묶음에 홀수 하나씩 배정
            int remainOdd = odd - oddGroups;

            if (remainOdd < 0) continue;

            // 홀수 그룹을 만든 이후 짝수 그룹에 홀수를 넣으려면 남은 홀수는 반드시 짝수 개여야 함
            if (remainOdd % 2 != 0) continue;

            // 남은 홀수 2개도 짝수 합 묶음 하나를 만들 수 있음
            int available = even + remainOdd / 2;

            if (available >= evenGroups) {
                ans = k;
            }
        }

        System.out.println(ans);
    }
}
