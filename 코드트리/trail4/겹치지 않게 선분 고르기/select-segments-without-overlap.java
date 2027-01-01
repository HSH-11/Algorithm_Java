import java.util.Scanner;

public class Main {
    static int n;
    static int answer = 0;
    static int[][] segments;
    static boolean[] selected;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        segments = new int[n][2];
        selected = new boolean[n];

        for (int i = 0; i < n; i++) {
            segments[i][0] = sc.nextInt();
            segments[i][1] = sc.nextInt();
        }
        
        choose(0, 0);

        System.out.print(answer);
    }

    private static void choose(int index, int count) {
        
        // 모든 선분을 확인한 경우
        if (index == n) {
            answer = Math.max(answer, count);
            return;
        }

        // 현재 선택 개수로 남은 선분을 모두 선택해도 정답을 갱신할 수 없다면 종료
        if (count + (n - index) <= answer) {
            return;
        }

        // 1. 현재 선분을 선택하지 않는 경우
        choose(index + 1, count);

        // 2. 현재 선분을 선택하는 경우
        if (canSelect(index)) {
            selected[index] = true;
            choose(index + 1, count + 1);
            selected[index] = false;
        }
    }

    private static boolean canSelect(int index) {

        int start = segments[index][0];
        int end = segments[index][1];

        for (int i = 0; i < index; i++) {
            if (!selected[i]) {
                continue;
            }

            int prevStart = segments[i][0];
            int prevEnd = segments[i][1];

            // 두 선분이 겹치는 경우
            if (start <= prevEnd && prevStart <= end) {
                return false;
            }
        }

        return true;
        
    }
}