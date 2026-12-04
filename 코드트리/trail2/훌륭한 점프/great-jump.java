import java.util.Scanner;
public class Main {
    static int n, k;
    static int[] arr;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        

        for (int a = Math.max(arr[0], arr[n - 1]); a <= 100; a++) {
            if (isPossible(a)) {
                System.out.print(a);
                break;
            }
        }


    }

    public static boolean isPossible(int maxVal) {
        
        int lastIdx = 0;

        for (int i = 1; i < n; i++) {
            if (arr[i] <= maxVal) {
                if (i - lastIdx > k)
                    return false;
                lastIdx = i;
            }
        }

        return true;
    }
}