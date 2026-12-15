import java.util.Scanner;
import java.util.Stack;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(') {
                st.push('(');
            }
            else {
                if (st.isEmpty()) {
                    System.out.print("No");
                    return;
                }
                st.pop();
            }
        }

        if (st.size() == 0)
            System.out.print("Yes");
        else
            System.out.print("No");
    }
}