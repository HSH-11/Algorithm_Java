import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int N = sc.nextInt();

        int A = 0;
        int B = 0;
        int C = 0;

        boolean aFirst = true;
        boolean bFirst = true;
        boolean cFirst = true;

        int ans = 0;

        for (int i = 0; i < N; i++) {
            char student = sc.next().charAt(0);
            int s = sc.nextInt();

            if (student == 'A') {
                A += s;
            } else if (student == 'B') {
                B += s;
            } else {
                C += s;
            }

            int max = Math.max(A, Math.max(B, C));

            boolean newA = A == max;
            boolean newB = B == max;
            boolean newC = C == max;

            // 명예의 전당 조합이 변경되었는지 확인
            if (aFirst != newA ||
                bFirst != newB ||
                cFirst != newC) {
                ans++;
            } 

            // 현재 명예의 전당 상태 갱신
            aFirst = newA;
            bFirst = newB;
            cFirst = newC;
        }

        System.out.println(ans);
        

    }
}