import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();

        char[] arr = a.toCharArray();

        boolean changed = false;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '0') {
                arr[i] = '1';
                changed = true;
                break;
            }
        }

        // 모든 자리가 1이라면 가장 오른쪽을 0으로 변경
        if (!changed) {
            arr[arr.length - 1] = '0';
        }

        System.out.print(Integer.parseInt(new String(arr), 2));
        

    }
}