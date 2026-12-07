import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();
        
        int ans = Integer.MAX_VALUE;
        
        // 순간 이동 사용하지 않는 경우
        ans = Math.min(ans, Math.abs(A-B));

        // 순간 이동 사용하는 경우
        //   A -> x -> y -> B
        ans = Math.min(ans, Math.abs(x - A) + Math.abs(B - y));

        //   A -> y -> x -> B
        ans = Math.min(ans, Math.abs(y - A) + Math.abs(B - x));

        System.out.print(ans);
    }
}