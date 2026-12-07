
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[3];

        for (int i = 0; i < 3; i++) {
            arr[i] = sc.nextInt();
        }

        // 서 있는 순서는 상관없기에 정렬 가능
        Arrays.sort(arr);

        int a = arr[0];
        int b = arr[1];
        int c = arr[2];

        int gap1 = b - a;
        int gap2 = c - b;
        
        // 처음부터 연속된 경우
        if (gap1 == 1 && gap2 == 1)
            System.out.print("0");
        else if (gap1 == 2 || gap2 == 2)
            System.out.print("1");
        else
            System.out.print("2");

    }
}