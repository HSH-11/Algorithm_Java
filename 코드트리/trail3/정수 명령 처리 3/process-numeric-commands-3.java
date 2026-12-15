import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            String cmd = sc.next();

            if (cmd.equals("push_front")) {
                int num = sc.nextInt();
                deque.addFirst(num);
            }
            else if (cmd.equals("push_back")) {
                int num = sc.nextInt();
                deque.addLast(num);
            }
            else if (cmd.equals("pop_front")) {
                System.out.println(deque.removeFirst());
            }
            else if (cmd.equals("pop_back")) {
                System.out.println(deque.removeLast());
            }
            else if (cmd.equals("size")) {
                System.out.println(deque.size());
            }
            else if (cmd.equals("empty")) {
                System.out.println(deque.isEmpty() ? 1 : 0);
            }
            else if (cmd.equals("front")) {
                System.out.println(deque.getFirst());
            }
            else if (cmd.equals("back")) {
                System.out.println(deque.getLast());
            }
        }
    }
}
