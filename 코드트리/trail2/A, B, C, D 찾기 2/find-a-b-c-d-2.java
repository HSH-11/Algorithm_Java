import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[15];
        for (int i = 0; i < 15; i++) {
            arr[i] = sc.nextInt();
        }
        
        int[] temp = arr.clone();
        Arrays.sort(temp);

        for (int a = 1; a <= 40; a++) {
            for (int b = a; b <= 40; b++) {
                for (int c = b; c <= 40; c++) {
                    for (int d = c; d <= 40; d++) {
                        int[] nums = new int[15];
                        nums[0] = a;
                        nums[1] = b;
                        nums[2] = c;
                        nums[3] = d;
                        nums[4] = a + b;
                        nums[5] = b + c;
                        nums[6] = c + d; 
                        nums[7] = d + a;
                        nums[8] = a + c;
                        nums[9] = b + d;
                        nums[10] = a + b + c;
                        nums[11] = a + b + d;
                        nums[12] = a + c + d;
                        nums[13] = b + c + d;
                        nums[14] = a + b + c + d;

                        Arrays.sort(nums);

                        boolean isFound = true;

                        for (int i = 0; i < 15; i++) {
                            if (temp[i] != nums[i]) {
                                isFound = false;
                                break;
                            }
                        }

                        if (isFound) {
                            System.out.print(a + " " + b + " " + c + " " + d);
                            return;
                        }

                    }
                }
            }
        }
    }
}