
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.ListIterator;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        String[] input = br.readLine().split(" ");
        int n = Integer.parseInt(input[0]);
        int m = Integer.parseInt(input[1]);

        String s = br.readLine();

        LinkedList<Character> l = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            l.add(s.charAt(i));
        }

        ListIterator<Character> it = l.listIterator(n);

        for (int i = 0; i < m; i++) {
            String command = br.readLine();

            if (command.equals("L")) {
                if (it.hasPrevious()) {
                    it.previous();
                }
            }
            else if (command.equals("R")) {
                if (it.hasNext()) {
                    it.next();
                }
            }
            else if (command.equals("D")) {
                if (it.hasNext()) {
                    it.next();
                    it.remove();
                }
            }
            else if (command.startsWith("P")) {
                it.add(command.charAt(2));
            }
        }

        StringBuilder sb = new StringBuilder();

        for (char c : l) {
            sb.append(c);
        }

        System.out.println(sb);
    }
}
