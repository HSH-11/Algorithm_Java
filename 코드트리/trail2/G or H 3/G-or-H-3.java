import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] x = new int[n];
        char[] sign = new char[n];

        for (int i = 0; i < n; i++) {
            x[i] = sc.nextInt();
            sign[i] = sc.next().charAt(0);
        }
        
        int answer = 0;

        for (int s = 1; s <= 10000; s++) {
            int score = 0;

            for (int i = 0; i < n; i++) {
                if (s <= x[i] && x[i] <= s + k) {
                    if (sign[i] == 'G') {
                        score += 1;
                    } else {
                        score += 2;
                    }
                }
            }

            answer = Math.max(answer, score);
        }

        System.out.print(answer);
    }
}