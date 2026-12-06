import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        
        int total = (b - a) + (d - c);

        int start = Math.max(a, c);
        int end = Math.min(b,d);

        int overlap = Math.max(0, end - start);

        System.out.print(total - overlap);
    }
}