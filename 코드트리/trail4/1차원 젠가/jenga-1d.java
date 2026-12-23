import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] blocks = new int[n];

        for (int i = 0; i < n; i++) {
            blocks[i] = sc.nextInt();
        }

        int s1 = sc.nextInt();
        int e1 = sc.nextInt();
        int s2 = sc.nextInt();
        int e2 = sc.nextInt();

        // 첫 번째 제거
        blocks = removeBlocks(blocks, s1, e1);

        // 두 번째 제거
        blocks = removeBlocks(blocks, s2, e2);

        System.out.println(blocks.length);
        for (int i = 0; i < blocks.length; i++) {
            System.out.println(blocks[i]);
        }
    }

    public static int[] removeBlocks(int[] blocks, int s, int e) {
        int endOfArray = blocks.length;
        int[] temp = new int[endOfArray];
        int endOfTempArray = 0;

        for (int i = 0; i < endOfArray; i++) {
            if (i < s - 1 || i > e - 1) {
                temp[endOfTempArray] = blocks[i];
                endOfTempArray++;
            }
        }

        int[] result = new int[endOfTempArray];

        for (int i = 0; i < endOfTempArray; i++) {
            result[i] = temp[i];
        }

        return result;
    }
}