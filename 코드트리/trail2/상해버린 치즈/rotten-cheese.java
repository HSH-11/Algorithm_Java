import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); // 사람 수
        int M = sc.nextInt(); // 치즈의 수
        int D = sc.nextInt(); // 치즈 먹은 기록 수
        int S = sc.nextInt(); // 아픈 기록 수

        int[] eatPerson = new int[D];
        int[] eatCheese = new int[D]; // 치즈 번호
        int[] eatTime = new int[D];
        for (int i = 0; i < D; i++) {
            eatPerson[i] = sc.nextInt();
            eatCheese[i] = sc.nextInt();
            eatTime[i] = sc.nextInt();
        }

        int[] sickPerson = new int[S];
        int[] sickTime = new int[S];
        for (int i = 0; i < S; i++) {
            sickPerson[i] = sc.nextInt();
            sickTime[i] = sc.nextInt();
        }

        int ans = 0;

        // 상한 치즈 후보 선택
        for (int cheese = 1; cheese <= M; cheese++) {

            boolean possible = true;

            // 모든 아픈 사람이 해당 치즈를 먹었는지 확인
            for (int i = 0; i < S; i++) {
                boolean found = false;

                for (int j = 0; j < D; j++) {
                    if (eatPerson[j] == sickPerson[i] && eatCheese[j] == cheese && eatTime[j] < sickTime[i]) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    possible = false;
                    break;
                }
            }

            // 유효한 상한 치즈라면 약이 필요
            if (possible) {
                boolean[] visited = new boolean[N + 1];
                int cnt = 0;

                for (int j = 0; j < D; j++) {
                    if (eatCheese[j] == cheese && !visited[eatPerson[j]]) {
                        visited[eatPerson[j]] = true;
                        cnt++;
                    }
                }

                ans = Math.max(ans, cnt);
            }
        }

        System.out.print(ans);
    }
}
