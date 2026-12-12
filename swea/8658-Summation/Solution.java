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
			
			int max = 0, min = Integer.MAX_VALUE;
			for (int i = 0; i < 10; i++) {
				int num = Integer.parseInt(st.nextToken());
				int sum = 0;
				while(num > 0) {
					sum += num % 10;
					num /= 10;
				}
				
				max = Math.max(max, sum);
				min = Math.min(min, sum);
			}
			
			
			sb.append(max).append(' ').append(min).append('\n');
		}
		
		System.out.println(sb);
	}
}