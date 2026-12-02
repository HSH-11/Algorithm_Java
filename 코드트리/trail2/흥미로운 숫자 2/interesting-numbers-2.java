import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        int ans = 0;
        
        for (int i = x; i <= y; i++) {
            int num = i;
            int[] arr = new int[7];
            int arrNum = 0;

            while (num > 0) {
                int n = num % 10;
                arr[arrNum++] = n;
                num /= 10;
            }

            Arrays.sort(arr, 0, arrNum);

            if ((arr[0] != arr[arrNum - 1] && arr[0] == arr[arrNum - 2]) || (arr[0] != arr[arrNum - 1] && arr[1] == arr[arrNum - 1]))
                ans++;
        }

        System.out.print(ans);
    }
}