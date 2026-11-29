import java.io.SyncFailedException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        
        char[] c = A.toCharArray();

        int ans = 0;

        for (int i = 0; i < c.length - 1; i++) {
            if (c[i] == '(' && c[i+1] == '(') {
                for (int j = i + 2; j < c.length - 1; j++) {
                    if (c[j] == ')' && c[j+1] == ')') ans++;
                }
            }            
        }

        System.out.print(ans);
    }
}