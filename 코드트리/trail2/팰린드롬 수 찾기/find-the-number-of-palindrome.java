import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        int ans = 0;
        
        for (int i = x; i <= y; i++) {
            boolean isPalindrome = true;
            String num = Integer.toString(i);
            
            for (int j = 0; j < num.length() / 2; j++) {
                if (num.charAt(j) == num.charAt(num.length() - j - 1)) {
                    continue;
                }
                isPalindrome = false;
                break;
            }

            if (isPalindrome) ans++;

        }

        System.out.print(ans);
    }
}