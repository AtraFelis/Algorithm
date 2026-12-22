import java.io.*;
import java.util.*;

public class Main {
    static final int H = 12;
    static final int W = 6;

    static final int[] DR = { 0, 1, 0, -1 };
    static final int[] DC = { 1, 0, -1, 0 };

    static char[][] field;
    static int ans = 0;

    public static class Puyo {
        int r, c;
        char color;

        public Puyo(int r, int c, char color) {
            this.r = r;
            this.c = c;
            this.color = color;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        field = new char[H][W];
        for (int i = 0; i < H; i++) {
            field[i] = br.readLine().toCharArray();
        }

        while (chain()) {
            fallPuyo();
            ans++;
        }

        System.out.println(ans);
    }

    public static boolean chain() {
        Queue<Puyo> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[H][W];

        // 연쇄가 한 번이라도 됐으면 true
        boolean flag = false;

        // findChain
        while (true) {
            Puyo p = findPuyo(visited);
            visited[p.r][p.c] = true;

            if (p.color == '.')
                break;

            queue.add(p);
            List<Puyo> record = new ArrayList<>();
            while (!queue.isEmpty()) {
                Puyo currPuyo = queue.poll();
                record.add(currPuyo);
                for (int i = 0; i < 4; i++) {
                    int nr = currPuyo.r + DR[i];
                    int nc = currPuyo.c + DC[i];

                    if (nr < 0 || nr >= H || nc < 0 || nc >= W || visited[nr][nc])
                        continue;

                    if (currPuyo.color == field[nr][nc]) {
                        queue.add(new Puyo(nr, nc, currPuyo.color));
                        visited[nr][nc] = true;
                    }
                }
            }

            // chain
            if (record.size() >= 4) {
                for (Puyo puyo : record) {
                    field[puyo.r][puyo.c] = '.';
                }
                flag = true;
            }
        }

        return flag;
    }

    public static Puyo findPuyo(boolean[][] visited) {
        int r = 0, c = 0;
        char color = '.';
        for (r = 0; r < H; r++) {
            for (c = 0; c < W; c++) {
                if (!visited[r][c] && field[r][c] != '.') {
                    color = field[r][c];
                    return new Puyo(r, c, color);
                }
                visited[r][c] = true;
            }
        }

        return new Puyo(0, 0, '.');
    }

    public static void fallPuyo() {
        for (int c = 0; c < W; c++) {
            int h = H - 1;
            for (int r = H - 1; r >= 0; r--) {
                if (field[r][c] != '.') {
                    if (r != h) {
                        field[h][c] = field[r][c];
                        field[r][c] = '.';
                    }
                    h--;
                }
            }
        }
    }
}
