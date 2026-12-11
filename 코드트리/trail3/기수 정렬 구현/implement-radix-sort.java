import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        int max = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            max = Math.max(max, arr[i]);
        }
            
        // 최대 자릿수 k
        int k = 0;
        while (max > 0) {
            k++;
            max /= 10;
        }

        // 기수 정렬
        for (int pos = 0; pos < k; pos++) {

            ArrayList<Integer>[] arrNew = new ArrayList[10];

            for (int i = 0; i < 10; i++) {
                arrNew[i] = new ArrayList<>();
            }

            for (int i = 0; i < n; i++) {
                int digit = (arr[i] / (int) Math.pow(10, pos)) % 10;
                arrNew[digit].add(arr[i]);
            }

            // 버킷 순서대로 다시 배열에 저장
            int idx = 0;

            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < arrNew[i].size(); j++) {
                    arr[idx++] = arrNew[i].get(j);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int num : arr) {
            sb.append(num).append(" ");
        }

        System.out.print(sb);
        
    }
}