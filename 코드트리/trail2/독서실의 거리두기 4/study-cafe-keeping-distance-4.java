import java.util.Scanner;

public class Main {

    static int n;
    static char[] arr;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        String seat = sc.next();
        arr = seat.toCharArray();

        int ans = Integer.MIN_VALUE;
        
        for (int i = 0; i < n; i++) {
            if (arr[i] == '1') continue;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] == '1') continue;

                arr[i] = '1';
                arr[j] = '1';

                int dist = getMinDist();

                ans = Math.max(dist, ans);

                arr[i] = '0';
                arr[j] = '0';
                
            }
        }

        System.out.print(ans);
    }

    public static int getMinDist() {
        int minDist = n;
        // 둘 다 1인 곳에 대해
        // 모든 쌍을 조사하여, 그 중 가장 가까운 거리를 구합니다.
        for(int i = 0; i < n; i++)
            for(int j = i + 1; j < n; j++)
                if(arr[i] == '1' && arr[j] == '1')
                    minDist = Math.min(minDist, j - i);
        
        return minDist;
    }
}