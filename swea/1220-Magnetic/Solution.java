import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        for (int tc = 1; tc <= 1; tc++) {
            sb.append('#').append(tc).append(' ');

            int n = Integer.parseInt(br.readLine());
            int[][] table = new int[n][n];
            for (int i = 0; i < n; i++) {
                st = new StringTokenizer(br.readLine());
                for (int j = 0; j < n; j++) {
                    table[i][j] = Integer.parseInt(st.nextToken());
                }
            }

            // 열을 기준으로만 각각 생각
            int ans = 0;
            for (int i = 0; i < n; i++) {
                int[] column = new int[n];

                System.out.printf("%d번째 열\n", i);

                // 열 옮기기
                for (int j = 0; j < n; j++) {
                    column[j] = table[i][j];
                }

                // 1. S극 제거
                int start = 0;
                for (int j = 0; j < n; j++) {
                    if (column[j] == 2)
                        column[j] = 0;
                    else if (column[j] == 1) {
                        start = j;
                        break;
                    }
                }

                // 2. N극 제거
                int end = 0;
                for (int j = n - 1; j >= 0; j--) {
                    if (column[j] == 1)
                        column[j] = 0;
                    else if (column[j] == 2) {
                        end = j;
                        break;
                    }
                }

                System.out.println(start + ", " + end);

                // 3. 교착 상태 확인
                int prev = column[start];
                for (int j = start + 1; i <= end; i++) {
                    if (column[j] == 0)
                        continue;

                    if (prev == 1 && column[j] == 2) {
                        prev = 2;
                        ans++;
                    }

                    if (column[j] == 1) {
                        prev = 1;
                    }
                }
            }
            sb.append(ans).append('\n');
        }

        System.out.println(sb);
    }
}
