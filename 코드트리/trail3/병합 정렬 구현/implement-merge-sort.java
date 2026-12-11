import java.util.Scanner;

public class Main {

    static int[] arr;
    static int[] merged;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        arr = new int[n];
        merged = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        merge_sort(0, n - 1);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            sb.append(arr[i]).append(" ");
        }

        System.out.println(sb);
    }

    public static void merge_sort(int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;

            merge_sort(low, mid);
            merge_sort(mid + 1, high);

            merge(low, mid, high);
        }
    }

    public static void merge (int low, int mid, int high) {
        int i = low;
        int j = mid + 1;
        int k = low;

        while (i <= mid && j <= high) {
            if (arr[i] <= arr[j]) {
                merged[k++] = arr[i++];
            }
            else {
                merged[k++] = arr[j++];
            }
        }

        // 왼쪽 구간에 남은 원소
        while (i <= mid) {
            merged[k++] = arr[i++];
        }

        // 오른쪽 구간에 남은 원소
        while (j <= high) {
            merged[k++] = arr[j++];
        }

        // 임시 배열의 결과를 원본 배열에 복사
        for (int p = low; p <= high; p++) {
            arr[p] = merged[p];
        }
    }
}