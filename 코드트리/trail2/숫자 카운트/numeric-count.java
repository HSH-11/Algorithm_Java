import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] num = new int[n];
        int[] count1 = new int[n];
        int[] count2 = new int[n];
        for (int i = 0; i < n; i++) {
            num[i] = sc.nextInt();
            count1[i] = sc.nextInt();
            count2[i] = sc.nextInt();
        }
        
        int ans = 0;

        for (int i = 123; i <= 987; i++) {

            int a = i / 100;
            int b = (i / 10) % 10;
            int c = i % 10;

            // 0이 포함되거나 중복 숫자가 있으면 제외
            if (a == 0 || b == 0 || c == 0) continue;

            if (a == b || b == c || a == c) continue;

            int[] candidate = {a, b, c};

            boolean possible = true;

            for (int j = 0; j < n; j++) {

                int x = num[j] / 100;
                int y = (num[j] / 10) % 10;
                int z = num[j] % 10;

                int[] question = {x, y, z};

                int cnt1 = 0;
                int cnt2 = 0;

                // 같은 위치와 다른 위치 비교
                for (int k = 0; k < 3; k++) {
                    for (int l = 0; l < 3; l++) {

                        if (candidate[k] == question[l]) {
                            if (k == l) {
                                cnt1++;
                            } else {
                                cnt2++;
                            }
                        }
                    }
                }

                // 카운트가 하나라도 다르면 불가능
                if (cnt1 != count1[j] || cnt2 != count2[j]) {
                    possible = false;
                    break;
                }
            }

            if (possible) ans++;
        }

        System.out.print(ans);    
    }
}