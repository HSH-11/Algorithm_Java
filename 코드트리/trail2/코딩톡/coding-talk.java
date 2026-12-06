import java.util.*;

// 모든 사람은 처음부터 참여자이고 참여 중일 때는 그 시점 이전의 모든 메시지를 읽으므로, 각 사람이 읽은 메시지는 항상 1번째부터 이어지는 구간이다.
// 그러므로 메시지 번호가 커질수록 그 메시지를 읽은 사람의 집합은 줄어들기만 하고, 미열람 인원 수는 감소하지 않는다.

// 이 성질을 이용하면
// 사람 c가 보낸 메시지 중 uj >= up인 메시지 j가 하나라도 있으면, c는 p번째 메시지를 확실히 읽었다
// 1) j >= P인 경우
//    c는 메시지 j를 보냈으므로 그 시점 이전의 모든 메시지를 읽었고, 여기에는 p번째 메시지가 포함
// 2) j < p인 경우
//    u가 비감소이므로 uj >= up는 uj = up를 뜻한다. 두 메시지의 독자 집합은 서로 포함 관계이면서 크기가 같으므로 완전히 같은 집합이고, c는 메시지 j의 독자이면서 p번째 메시지의 독자이기도 함.

public class Main {

    static final int MAX_M = 100;
    static int N, M, p;
    static char[] c = new char[MAX_M];
    static int[] u = new int[MAX_M];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        N = sc.nextInt();
        M = sc.nextInt();
        p = sc.nextInt();

        for(int i = 0; i < M; i++) {
            c[i] = sc.next().charAt(0);
            u[i] = sc.nextInt();
        }

        // 모두 읽은 채팅이라면 읽지 않은 사람은 없습니다.
        if(u[p - 1] == 0) {
            System.out.println();
            System.exit(0);
        }

        for (int i = 0; i < N; i++) {
            // read는 확실하게 채팅을 읽었으면 true
            char person = (char) ((int)'A' + i);
            boolean read = false;

            // 미열람 인원 수가 p번째 메시지의 미열람 인원 수보다 크거나 같은 
            // 메시지를 한 번이라도 보냈다면 그 이후에 메시지를 보냈다는 거니 확실하게 p번째 메시지를 읽었음
            for (int j = 0; j < M; j++) {
                if (u[j] >= u[p - 1] &&  c[j] == person)
                    read = true;
            }

            if (read == false)
                System.out.print(person + " ");
        }  

        System.out.println();
    }
}
