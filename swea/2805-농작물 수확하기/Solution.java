import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++) {
            int n = Integer.parseInt(br.readLine());
            sb.append('#').append(tc).append(' ');

            int ans = 0;
            for (int i = 0; i < n; i++) {
                char[] arr = br.readLine().toCharArray();

                if (i <= n / 2) {
                    for (int j = n / 2 - i; j < n - (n / 2 - i); j++) {
                        ans += arr[j] - '0';
                    }
                } else {
                    for (int j = (n / 2 - i) * -1; j < n - ((n / 2 - i) * -1); j++) {
                        ans += arr[j] - '0';
                    }
                }
            }
            sb.append(ans).append('\n');
        }

        System.out.println(sb);
    }
}
