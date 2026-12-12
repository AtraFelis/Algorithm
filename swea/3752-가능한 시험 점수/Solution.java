import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++) {
            sb.append('#').append(tc).append(' ');

            int n = Integer.parseInt(br.readLine());

            st = new StringTokenizer(br.readLine());

            int[] problems = new int[n + 1];
            problems[0] = 0;

            int sum = 0;
            for (int i = 1; i <= n; i++) {
                problems[i] = Integer.parseInt(st.nextToken());
                sum += problems[i];
            }
            boolean[] dp = new boolean[sum + 1];
            dp[0] = true;

            for (int score : problems) {
                for (int i = sum; i >= 0; i--) {
                    if (dp[i]) {
                        dp[i + score] = true;
                    }
                }
            }

            int ans = 0;
            for (boolean bool : dp) {
                ans += bool ? 1 : 0;
            }
            sb.append(ans).append('\n');
        }

        System.out.println(sb);
    }
}
