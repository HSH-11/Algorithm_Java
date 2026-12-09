import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 입력을 받습니다. 값이 최대 20만 개이므로 빠른 입력을 사용합니다.
        int n = Integer.parseInt(br.readLine().trim());

        int[] arr = new int[2 * n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < 2 * n; i++)
            arr[i] = Integer.parseInt(st.nextToken());
        
        Arrays.sort(arr);

        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            ans = Math.min(ans, arr[n + i] - arr[i]);
        }

        System.out.print(ans);
    }

}