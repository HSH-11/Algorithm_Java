import java.util.Scanner;

public class Main {
    static char[] str;
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String A = sc.next();
        str = A.toCharArray();

        n = str.length;

        int ans = Integer.MAX_VALUE;

        for (int k = 0; k < n; k++) {
            ans = Math.min(ans, runLengthEncoding());
        }
        
        System.out.print(ans);

    }

    public static int runLengthEncoding() {

        // 오른쪽 shift
        shift();

        StringBuilder sb = new StringBuilder();

        int prev = 0;

        // Run-Length 적용
        for (int i = 1; i < n; i++) {
            if (str[i] == str[prev])
                continue;
            
            sb.append(str[prev]).append(i - prev);
            prev = i;
        }

        // 마지막 그룹 처리
        sb.append(str[prev]).append(n - prev);

        return sb.length();

    }

    public static void shift() {
        char temp = str[n - 1];

        for (int i = n - 1; i >= 1; i--) {
            str[i] = str[i - 1];
        }

        str[0] = temp;
    }
}