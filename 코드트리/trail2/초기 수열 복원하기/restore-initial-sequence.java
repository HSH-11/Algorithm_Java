import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] S = new int[n - 1];

        for (int i = 0; i < n - 1; i++)
            S[i] = sc.nextInt();
        

        for (int start = 1; start <= n; start++) {

            int[] A = new int[n];
            boolean[] visited = new boolean[n + 1];

            A[0] = start;
            visited[start] = true;

            boolean valid = true;

            // 원소 복원
            for (int i = 0; i < n - 1; i++) {
                A[i + 1] = S[i] - A[i];

                if (A[i + 1] < 1 || A[i + 1] > n) {
                    valid = false;
                    break;
                }

                if (visited[A[i + 1]]) {
                    valid = false;
                    break;
                }

                visited[A[i + 1]] = true;
            }


            if (valid) {
                for (int i = 0; i < n; i++) {
                    System.out.print(A[i] + " ");
                }

                return;
            }
        }

    }
   
}