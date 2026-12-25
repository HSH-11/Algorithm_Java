import java.util.Scanner;

public class Main {
    static int[][] grid;
    static final int SIZE = 4;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        grid = new int[SIZE][SIZE];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        char dir = sc.next().charAt(0);
        
        // 중력 적용
        gravity(dir);

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void gravity(char dir) {
        int[] temp = new int[SIZE];

        for (int line = 0; line < SIZE; line++) {
            int count = 0;

            // 방향에 맞게 한 줄 추출 및 중력 작용
            for (int k = 0; k < SIZE; k++) {
                int r = 0;
                int c = 0;

                if (dir == 'L' || dir == 'R') {
                    r = line;
                    c = (dir == 'L') ? k : SIZE - 1 - k; // R은 오른쪽부터 채워나가야함
                } else {
                    r = (dir == 'U') ? k : SIZE - 1 - k; // D는 아래쪽부터 채워나가야함
                    c = line;
                }

                if (grid[r][c] != 0) {
                    temp[count++] = grid[r][c];
                }
            }

            // 같은 숫자 합치기
            int write = 0;
            
            for (int read = 0; read < count; read++) {
                if (read + 1 < count && temp[read] == temp[read + 1]) {
                    temp[write++] = temp[read] * 2;
                    read++;
                }
                else {
                    temp[write++] = temp[read];
                }
            }

            // 결과를 격자에 반영
            for (int k = 0; k < SIZE; k++) {
                int r = 0;
                int c = 0;

                if (dir == 'L' || dir == 'R') {
                    r = line;
                    c = (dir == 'L') ? k : SIZE - 1 - k;
                } else {
                    r = (dir == 'U') ? k : SIZE - 1 - k;
                    c = line;
                }

                grid[r][c] = (k < write) ? temp[k] : 0;
            }
        }
    }
}