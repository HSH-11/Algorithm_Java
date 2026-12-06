
import java.util.*;

public class Main {

    static int N, M, p;
    static int[] last;
    static int[] cnt;

    // 특정 사람이 특정 시점에 미열람이 되는 것이 가능한지 검사
    static boolean possible(int person, int time) {

        int[] people = new int[N - 1];
        int idx = 0;

        // 해당 사람을 제외한 나머지 사람들의 마지막 작성 시점
        for (int i = 0; i < N; i++) {
            if (i == person) continue;
            people[idx++] = last[i];
        }

        // 특정 사람이 time 시점에 미열람이 되도록 배정
        int[] slots = new int[N - 1];
        idx = 0;

        for (int i = 0; i <= M; i++) {
            int count = cnt[i];

            if (i == time) {
                count--;
            }

            if (count < 0) return false;

            for (int j = 0; j < count; j++) {
                slots[idx++] = i;
            }
        }

        // 모든 사람에게 배정할 시점이 있어야 함
        if (idx != N - 1) return false;

        Arrays.sort(people);
        Arrays.sort(slots);

        // 마지막 작성 시점보다 빠른 시점에
        // 미열람이 되는 경우가 있는지 검사
        for (int i = 0; i < N - 1; i++) {
            if (people[i] > slots[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        N = sc.nextInt();
        M = sc.nextInt();
        p = sc.nextInt();

        last = new int[N];
        int[] unread = new int[M + 1];

        for (int i = 1; i <= M; i++) {
            char c = sc.next().charAt(0);
            unread[i] = sc.nextInt();

            last[c - 'A'] = i;
        }

        // 각 시점별 미열람 시작 인원수
        cnt = new int[M + 1];

        int prev = 0;

        for (int i = 1; i <= M; i++) {
            cnt[i - 1] = unread[i] - prev;
            prev = unread[i];
        }

        // 마지막 메시지 이후 미열람이 되는 사람
        cnt[M] = N - unread[M];

        StringBuilder sb = new StringBuilder();

        // 각 사람이 p번째 메시지를 읽지 않았을 가능성 검사
        for (int person = 0; person < N; person++) {

            // 마지막 작성 메시지 이후부터 p번째 메시지 이전까지
            for (int t = last[person]; t < p; t++) {

                if (cnt[t] == 0) continue;

                if (possible(person, t)) {
                    sb.append((char)('A' + person)).append(" ");
                    break;
                }
            }
        }

        System.out.println(sb);
        sc.close();
    }
}
