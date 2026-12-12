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
			
			boolean[] submit = new boolean[n + 1];

			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < k; i++) {
				submit[Integer.parseInt(st.nextToken())] = true;
			}
			
			for (int i = 1; i < submit.length; i++) {
				if(!submit[i])
					sb.append(i).append(' ');
			}
			
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}