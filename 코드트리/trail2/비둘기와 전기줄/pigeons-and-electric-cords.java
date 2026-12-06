import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        char[] pos = new char[11];

        int cnt = 0;
        // l : 0 r : 1
        for (int i = 0; i < N; i++) {
            int pigeon = sc.nextInt();
            int moveDir = sc.nextInt();
            
            if (pos[pigeon] == '\0') {
                pos[pigeon] = moveDir == 0 ? 'l' : 'r';
                continue; 
            }

            if (pos[pigeon] == 'l') {
                if (moveDir == 0) continue;
                else {
                    pos[pigeon] = 'r';
                    cnt++;
                }
            }
            else if (pos[pigeon] == 'r') {
                if (moveDir == 1) continue;
                else {
                    pos[pigeon] = 'l';
                    cnt++;
                }
            }
        }

        System.out.print(cnt);
        
    }
}