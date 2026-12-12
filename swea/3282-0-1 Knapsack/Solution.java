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

			st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			int k = Integer.parseInt(st.nextToken());
			
			int[][] dp = new int[n][k + 1];
			
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				int v = Integer.parseInt(st.nextToken());
				int c = Integer.parseInt(st.nextToken());
				
				if(i == 0) {
					for (int j = v; j <= k; j++) {
						dp[i][j] = c;
					} 
					continue;
				}
				
				for (int j = 0; j <= k; j++) {
					if(j < v) {
						dp[i][j] = dp[i-1][j];
					}
					else {
						dp[i][j] = Math.max(dp[i-1][j], dp[i-1][j-v] + c);
					}
				}				
			}
			
			sb.append(dp[n-1][k]).append('\n');
		}
		
		System.out.println(sb);
	}
}