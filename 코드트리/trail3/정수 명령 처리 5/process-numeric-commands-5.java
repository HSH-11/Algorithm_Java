
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> arrList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String cmd = sc.next();

            if (cmd.equals("push_back")) {
                int num = sc.nextInt();
                arrList.add(num);
            }
            else if (cmd.equals("get")) {
                int num = sc.nextInt();
                System.out.println(arrList.get(num - 1));
            }
            else if (cmd.equals("pop_back")) {
                arrList.remove(arrList.size() - 1);
            }
            else if (cmd.equals("size")) {
                System.out.println(arrList.size());
            }
        }
    }
}
