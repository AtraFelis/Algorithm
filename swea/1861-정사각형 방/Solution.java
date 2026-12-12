import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
    private static class Room {
        int x, y, num;

        public Room(int x, int y, int num) {
            this.x = x;
            this.y = y;
            this.num = num;
        }
    }

    private static int map[][];
    private static int n;
    private static int[] records;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++) {
            n = Integer.parseInt(br.readLine());

            map = new int[n][n];
            records = new int[n + 1];

            for (int i = 0; i < n; i++) {
                // 하나의 방에서 dfs -> 이 중 가장 많이 이동한 수를 기록
                // 수가 커져야만 이동할 수 있어서 시간초과는 안 날 거 같기도?
                st = new StringTokenizer(br.readLine());
                for (int j = 0; j < n; j++) {
                    map[i][j] = Integer.parseInt(st.nextToken());
                }
                
            }
        }
    }
}
