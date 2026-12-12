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
			int m = Integer.parseInt(st.nextToken());
			 
			int[] ans = new int[2];
			ans[0] = 0; // 동점자 수
			ans[1] = 0; // 1등 점수
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				int sum = 0;
				for (int j = 0; j < m; j++) {
					sum += Integer.parseInt(st.nextToken());
				}
				
				if(ans[1] < sum) {
					ans[0] = 1;
					ans[1] = sum;
				} else if(ans[1] == sum) {
					ans[0]++;
				}
			}
			
			sb.append(ans[0]).append(' ').append(ans[1]).append('\n');
		}
		
		System.out.println(sb);
	}
}