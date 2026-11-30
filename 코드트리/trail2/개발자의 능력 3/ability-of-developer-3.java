import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ability = new int[6];
        int total = 0;
        for (int i = 0; i < 6; i++) {
            ability[i] = sc.nextInt();
            total += ability[i];
        }
        
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < 6; i++) {
            for (int j = i + 1; j < 6; j++) {
                for (int k = j + 1; k < 6; k++) {
                    int sum = ability[i] + ability[j] + ability[k];
                    
                    ans = Math.min(ans, Math.abs((total - sum) - sum));
                }
            }
        }

        System.out.print(ans);
    }

}