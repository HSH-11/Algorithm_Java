import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int count = 1;

        // 수열의 마지막 원소부터 연속해서 확인했을 때, 오름차순으로 정렬되어 있는 가장 긴 구간
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] < arr[i + 1]) { // 오름차순 조건 만족
                count++;
            }
            else {
                break;
            }
        }

        System.out.print(n - count);
        
    }
}