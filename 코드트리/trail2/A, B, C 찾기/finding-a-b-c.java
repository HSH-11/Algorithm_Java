import java.util.Arrays;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[7];
        for (int i = 0; i < 7; i++) {
            arr[i] = sc.nextInt();
        }
        
        Arrays.sort(arr);

        int total = arr[6];
        int a = 0;
        int b = 0;
        int c = 0;

        for (int i = 0; i < 7; i++) {
            for (int j = i + 1; j < 7; j++) {
                for (int k = j + 1; k < 7; k++) {
                    if (arr[i] + arr[j] + arr[k] == total) {
                        a = arr[i]; 
                        b = arr[j];
                        c = arr[k];
                        System.out.print(a + " " + b + " " + c);
                        return;                
                    }
                }
            }
        }
    }
}