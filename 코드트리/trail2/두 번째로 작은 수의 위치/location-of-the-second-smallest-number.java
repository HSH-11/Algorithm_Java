import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        int[] count = new int[101];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
            count[arr[i]]++;
        }

        int first = -1;
        int second = -1;

        // 두 번째로 작은 서로 다른 값 찾기
        for (int i = 1; i <= 100; i++) {
            if (count[i] > 0) {
                if (first == -1) {
                    first = i;
                }
                else {
                    second = i;
                    break;
                }
            }
        }

        int ans = -1;

        if (second != -1 && count[second] == 1) {
            for (int i = 0; i < N; i++) {
                if (arr[i] == second) {
                    ans = i + 1;
                    break;
                }
            }
        }

        System.out.print(ans);

    }
}