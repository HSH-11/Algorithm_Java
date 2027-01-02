import java.util.Scanner;
public class Main {

    static int[] selected = new int[6];
    static int answer = Integer.MIN_VALUE;
    static String expression;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        expression = sc.next();
        
        dfs(0);
        
        System.out.print(answer);
    }

    private static void dfs(int depth) {
        
        if (depth == 6) {
            answer = Math.max(answer, calc());
            return;
        }

        for (int i = 1; i <= 4; i++) {
            selected[depth] = i;
            dfs(depth + 1);
        }
    }

    private static int calc() {

        // 첫 번째 알파벳에 해당하는 숫자
        int result = selected[expression.charAt(0) - 'a'];

        for (int i = 1; i < expression.length(); i += 2) {
            char op = expression.charAt(i);

            // 연산자 다음에 등장하는 알파벳
            int num = selected[expression.charAt(i + 1) - 'a'];

            switch (op) {
                case '+':
                    result += num;
                    break;

                case '-':
                    result -= num;
                    break;

                case '*':
                    result *= num;
                    break;
            }
        }

        return result;
    }
}