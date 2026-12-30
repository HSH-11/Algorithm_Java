import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class Main {

    // U, D, R, L
    static final int[] dx = {0, 0, 1, -1};
    static final int[] dy = {1, -1, 0, 0};

    static ArrayList<Marble> marbles;
    static int lastCrashTime;

    static class Marble implements Comparable<Marble> {
        int x, y;
        int w, dir, num;

        Marble(int x, int y, int w, int dir, int num) {
            this.x = x;
            this.y = y;
            this.w = w;
            this.dir = dir;
            this.num = num;
        }

        @Override
        public int compareTo(Marble m) {
            if (this.w != m.w) {
                return Integer.compare(m.w, this.w); // 무게 내림차순
            }
            return Integer.compare(m.num, this.num); // 번호 내림차순
        }
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0;
        private int len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) {
                    return -1;
                }
            }
            return buffer[ptr++];
        }

        String next() throws IOException {
            int c;
            do {
                c = readByte();
                if (c == -1) {
                    return null;
                }
            } while (c <= ' ');

            StringBuilder sb = new StringBuilder();
            while (c > ' ') {
                sb.append((char) c);
                c = readByte();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            int c;
            do {
                c = readByte();
                if (c == -1) {
                    return Integer.MIN_VALUE;
                }
            } while (c <= ' ');

            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }

            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int t = fs.nextInt();
        if (t == Integer.MIN_VALUE) {
            return;
        }

        StringBuilder sb = new StringBuilder();

        for (int tc = 0; tc < t; tc++) {
            int n = fs.nextInt();

            marbles = new ArrayList<>(n);
            lastCrashTime = -1;

            for (int i = 0; i < n; i++) {
                int x = fs.nextInt() * 2;
                int y = fs.nextInt() * 2;
                int w = fs.nextInt();
                int dir = toDir(fs.next().charAt(0));

                marbles.add(new Marble(x, y, w, dir, i + 1));
            }

            // 0.5초 단위로 최대 4000번 시뮬레이션
            for (int time = 1; time <= 4000; time++) {
                if (marbles.size() <= 1) {
                    break;
                }
                simulate(time);
            }

            sb.append(lastCrashTime).append('\n');
        }

        System.out.print(sb);
    }

    private static void simulate(int time) {
        moveAll();
        boolean collided = resolveCollisions();
        if (collided) {
            lastCrashTime = time;
        }
    }

    private static void moveAll() {
        for (int i = 0; i < marbles.size(); i++) {
            Marble m = marbles.get(i);
            m.x += dx[m.dir];
            m.y += dy[m.dir];
        }
    }

    private static boolean resolveCollisions() {
        if (marbles.isEmpty()) {
            return false;
        }

        marbles.sort((a, b) -> {
            if (a.x != b.x) {
                return Integer.compare(a.x, b.x);
            }
            if (a.y != b.y) {
                return Integer.compare(a.y, b.y);
            }
            return a.compareTo(b); // 같은 좌표면 우선순위 높은 구슬이 앞으로
        });

        ArrayList<Marble> survivors = new ArrayList<>(marbles.size());
        boolean collided = false;

        int i = 0;
        int size = marbles.size();
        while (i < size) {
            Marble base = marbles.get(i);
            int j = i + 1;
            while (j < size) {
                Marble next = marbles.get(j);
                if (next.x != base.x || next.y != base.y) {
                    break;
                }
                j++;
            }

            if (j - i >= 2) {
                collided = true;
            }
            survivors.add(base);
            i = j;
        }

        marbles = survivors;
        return collided;
    }

    private static int toDir(char d) {
        switch (d) {
            case 'U': return 0;
            case 'D': return 1;
            case 'R': return 2;
            case 'L': return 3;
            default: return -1;
        }
    }
}