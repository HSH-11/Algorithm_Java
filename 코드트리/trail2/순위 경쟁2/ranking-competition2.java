import java.util.Scanner;
public class Main {

    static int n;
    static char[] c;
    static int[] s;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

        c = new char[n];
        s = new int[n];

        for (int i = 0; i < n; i++) {
            c[i] = sc.next().charAt(0);
            s[i] = sc.nextInt();
        }
        
        int a = 0;
        int b = 0;
        int status = 2; // A(0), B(1), A,B(2)
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            
            if (c[i] == 'A') 
                a += s[i];
            else    
                b += s[i];

            // 두 점수가 같으면
            if (a == b) {
                if (status != 2)
                    cnt++;

                status = 2;
            }
            else if (a > b) {
                if (status != 0)
                    cnt++;

                status = 0;
            }
            else {
                if (status != 1)
                    cnt++;
                
                status = 1;
            }
        }

        System.out.print(cnt);
    }
}