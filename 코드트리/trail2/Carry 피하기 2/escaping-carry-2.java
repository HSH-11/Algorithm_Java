import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int ans = -1;
        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    boolean carry = false;
                    int n1 = arr[i];
                    int n2 = arr[j];
                    int n3 = arr[k];


                    // 캐리 발생 여부
                    while (n1 > 0 || n2 > 0 || n3 > 0) {
                        if ((n1 % 10) + (n2 % 10) + (n3 % 10) >= 10) {
                            carry = true;
                            break;
                        }

                        n1 /= 10;
                        n2 /= 10;
                        n3 /= 10;
                    }

                    if (!carry) {
                        int sum = arr[i] + arr[j] + arr[k];
                        ans = Math.max(sum, ans);
                    }

                }
            }
        }

        System.out.print(ans);
    }
}