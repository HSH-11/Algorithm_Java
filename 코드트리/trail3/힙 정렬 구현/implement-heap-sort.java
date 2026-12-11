import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();
        }

        heap_sort(arr, n);

        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= n; i++) {
            sb.append(arr[i]).append(" ");
        }

        System.out.println(sb);
    }

    // 최대 힙 구조 유지
    public static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int l = i * 2;
        int r = i * 2 + 1;

        // 왼쪽 자식과 비교
        if (l <= n && arr[l] > arr[largest]) {
            largest = l;
        }

        // 오른쪽 자식과 비교
        if (r <= n && arr[r] > arr[largest]) {
            largest = r;
        }

        // 부모보다 큰 자식이 있다면 교환
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    // 힙 정렬
    public static void heap_sort(int[] arr, int n) {

        // 1. 최대 힙 구성
        for (int i = n / 2; i >= 1; i--) {
            heapify(arr, n, i);
        }

        // 2. 최댓값을 배열 뒤로 이동
        for (int i = n; i > 1; i--) {
            int temp = arr[1];
            arr[1] = arr[i];
            arr[i] = temp;

            // 힙 크기를 줄이고 다시 힙 구성
            heapify(arr, i - 1, 1);
        }
    }
}
