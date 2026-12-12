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
			int cur = Integer.parseInt(st.nextToken());
			int upLevel = 0, downLevel = 0;
			for (int i = 1; i < n; i++) {
				int next = Integer.parseInt(st.nextToken());
				int level = cur - next;
				
				if(level < 0) {
					upLevel = Math.max(upLevel, -level);
				} else {
					downLevel = Math.max(downLevel, level);
				}
				
				cur = next;
			}		
			
			
			sb.append(upLevel).append(' ').append(downLevel).append('\n');
		}
		
		System.out.println(sb);
	}
}