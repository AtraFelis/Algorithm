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
			sb.append('#').append(tc).append('\n');

			int n = Integer.parseInt(br.readLine());
			int docIdx = 1;
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				char c = st.nextToken().charAt(0);
				int k = Integer.parseInt(st.nextToken());
				
				for (int j = 0; j < k; j++) {
					sb.append(c);
					
					if(docIdx++ == 10) {
						docIdx = 1;
						sb.append('\n');
					}
				}
			}
			
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}