import java.util.Arrays;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] ability = new int[6];

        for (int i = 0; i < 6; i++) {
            ability[i] = sc.nextInt();
        }

        Arrays.sort(ability);

        int sum1 = ability[0] + ability[5];
        int sum2 = ability[1] + ability[4];
        int sum3 = ability[2] + ability[3];

        int min = Math.min(sum1, Math.min(sum2, sum3));
        int max = Math.max(sum1, Math.max(sum2, sum3));

        System.out.print(max - min);
        
    }
}