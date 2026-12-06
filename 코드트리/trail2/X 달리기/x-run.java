import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        for (int t = 1; t <= x; t++) {

            long maxDist = (long)(t + 1) * (t + 1) / 4;

            if (maxDist >= x) {
                System.out.println(t);
                break;
            }
        }
    }
}
