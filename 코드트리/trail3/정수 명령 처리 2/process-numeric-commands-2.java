import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            String cmd = sc.next();

            if (cmd.equals("push")) {
                int num = sc.nextInt();
                queue.offer(num);
            }
            else if (cmd.equals("pop")) {
                System.out.println(queue.poll());
            }
            else if (cmd.equals("size")) {
                System.out.println(queue.size());
            }
            else if (cmd.equals("empty")) {
                System.out.println(queue.isEmpty() ? 1 : 0);
            }
            else if (cmd.equals("front")) {
                System.out.println(queue.peek());
            }
        }
    }
}
