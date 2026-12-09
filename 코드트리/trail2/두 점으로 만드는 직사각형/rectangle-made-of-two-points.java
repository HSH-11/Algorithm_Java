import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt(); 
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        int a1 = sc.nextInt();
        int b1 = sc.nextInt();
        int a2 = sc.nextInt();
        int b2 = sc.nextInt();
        
        int minX1 = Math.min(x1, a1);
        int minY1 = Math.min(y1, b1);
        int maxX2 = Math.max(x2, a2);
        int maxY2 = Math.max(y2, b2); 

        int ans = (maxX2 - minX1) * (maxY2 - minY1);

        System.out.print(ans);
    }
}