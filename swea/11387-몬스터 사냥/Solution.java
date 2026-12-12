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
			long ans = 0L;
			long D = Long.parseLong(st.nextToken());
			long L = Long.parseLong(st.nextToken());
			long N = Long.parseLong(st.nextToken());
			
			for (int i = 0; i < N; i++) {
				// 정수 유지해야하므로 10의 배수인 D에서 나누기
				ans += D + D / 100 * i * L;
			}
			
			// 
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}