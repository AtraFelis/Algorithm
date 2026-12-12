import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');
			
			int x = Integer.parseInt(br.readLine());
			
			boolean[] cnt = new boolean[10];
			while(x > 0) {
				cnt[x % 10] = true;
				x /= 10;
			}
			
			int ans = 0;
			for (boolean b : cnt) {
				ans += b ? 1 : 0;
			}
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}