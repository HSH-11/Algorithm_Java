import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        int t = 0;
        int leftDist = x;
        int v = 1;

        while(true) {
            leftDist -= v;
            t++;

            if (leftDist == 0)
                    break;
            
            // 속도를 1 더 높이면 이동거리 (v+1) + v + (v-1) + ... + 2 + 1 만큼 이동
            // 즉, 남은 거리가 (v + 1) * (v + 2) / 2 보다 크거나 같아야 함
            if (leftDist >= (v + 1) * (v + 2) / 2)
                v++;
            

            // 속도 유지
            // v + (v-1) + ... + 2 + 1 만큼 이동
            else if (leftDist >= v * (v + 1) / 2 ) {
                // 아무것도 안함
            }

            // 무조건 속도를 줄여야 함
            else
                v--;
        }

        System.out.print(t);
    }
}
