
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        char[] arr = new char[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.next().charAt(0);
        }

        int cnt = 0;

        // A부터 순서대로 정렬
        for (int i = 0; i < n; i++) {

            // 현재 알파벳의 위치 찾기
            int pos = i;

            for (int j = i; j < n; j++) {
                if (arr[j] == 'A' + i) {
                    pos = j;
                    break;
                }
            }

            // 목표 위치까지 인접한 원소를 교환
            while (pos > i) {
                char temp = arr[pos];
                arr[pos] = arr[pos - 1];
                arr[pos - 1] = temp;

                pos--;
                cnt++;
            }
        }

        System.out.println(cnt);
    }
}
