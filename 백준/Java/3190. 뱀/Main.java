import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int k = Integer.parseInt(br.readLine());

        // 뱀 = 1, 사과 = 2
        int[][] board = new int[n][n];
        board[0][0] = 1;

        StringTokenizer st;
        for (int i = 0; i < k; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken()) - 1;
            int c = Integer.parseInt(st.nextToken()) - 1;
            board[r][c] = 2;
        }

        int L = Integer.parseInt(br.readLine());
        Map<Integer, Integer> rotation = new HashMap<>();
        for (int i = 0; i < L; i++) {
            st = new StringTokenizer(br.readLine());
            int sec = Integer.parseInt(st.nextToken());
            char c = st.nextToken().charAt(0);
            rotation.put(sec, (c == 'D' ? 1 : -1));
        }

        List<int[]> snake = new ArrayList<>();
        snake.add(new int[] { 0, 0 });
        int dir = 0;
        int sec = 0;

        // 우 하 좌 상
        int[] dr = { 0, 1, 0, -1 };
        int[] dc = { 1, 0, -1, 0 };
        while (true) {
            sec++;

            int r = snake.get(0)[0];
            int c = snake.get(0)[1];

            int nr = r + dr[dir];
            int nc = c + dc[dir];

            if (nr < 0 || nr >= n || nc < 0 || nc >= n) {
                break;
            }

            int last = snake.size() - 1;
            if (board[nr][nc] == 0) {
                board[snake.get(last)[0]][snake.get(last)[1]] = 0;
                for (int i = last; i > 0; i--) {
                    snake.get(i)[0] = snake.get(i - 1)[0];
                    snake.get(i)[1] = snake.get(i - 1)[1];
                }
                board[nr][nc] = 1;
                snake.set(0, new int[] { nr, nc });
            } else if (board[nr][nc] == 2) {
                snake.add(0, new int[] { nr, nc });
                board[nr][nc] = 1;
            } else {
                // 몸을 늘려서 머리를 옮긴 다음, 몸을 다시 줄이는 것이므로
                // 머리가 이동한 위치가 '맨 끝 꼬리'였다고 할지라도, 몸에 부딪힌 것으로 판정해야함
                // ㅅㅂ
                break;
            }

            // X초가 끝난 뒤에 이므로
            dir = (dir + 4 + rotation.getOrDefault(sec, 0)) % 4;
        }

        System.out.print(sec);
    }
}
