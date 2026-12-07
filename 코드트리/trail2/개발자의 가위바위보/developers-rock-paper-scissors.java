import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
            b[i] = sc.nextInt();
        }
        
        int ans = 0;

        //  가위(0), 바위(1), 보(2)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    if (i == j || j == k || k == i) continue;

                    int[] mapping = {i, j, k};
                    int win = 0;

                    for (int r = 0; r < n; r++) {
                        int n1 = mapping[a[r] - 1];
                        int n2 = mapping[b[r] - 1];

                        // 가위(0)가 보(2)를 이김
                        if ((n1 == 0 && n2 == 2) || (n1 == 1 &&  n2 == 0) || (n1 == 2 && n2 == 1))
                            win++;
                    }

                    ans = Math.max(ans, win);
                }            
            }
        }

        System.out.print(ans);
    }
}