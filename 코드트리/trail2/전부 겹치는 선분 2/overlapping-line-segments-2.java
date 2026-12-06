import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] x1 = new int[n];
        int[] x2 = new int[n];
        for (int i = 0; i < n; i++) {
            x1[i] = sc.nextInt();
            x2[i] = sc.nextInt();
        }

        boolean intersecting = false;
        
        for (int i = 0; i < n; i++) {
            int maxX1 = 1;
            int minX2 = 100;
            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                maxX1 = Math.max(maxX1, x1[j]);
                minX2 = Math.min(minX2, x2[j]);
    
            }
        
            // 만약 어느 한 선분이라도 시작점이 다른 선분의 끝점보다 뒤에 온다면
            // 선분이 전부 겹칠 수 없습니다.
            if(minX2 >= maxX1) {
                intersecting = true;
                break;
            }
        }

        if (intersecting)
            System.out.print("Yes");
        else
            System.out.print("No");
        
    }
}