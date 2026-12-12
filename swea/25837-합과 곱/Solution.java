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

			st = new StringTokenizer(br.readLine());
			long s = Long.parseLong(st.nextToken());
			long p = Long.parseLong(st.nextToken());
			
			boolean exist = false;
			for (long n = 1; n <= Math.sqrt(p) + 1; n++) {
				if(p % n != 0)
					continue;
				
				long m = p / n;
				if(m + n == s) {
					exist = true;
					break;
				}					
			}
			sb.append(exist ? "Yes" : "No").append('\n');
		}
		System.out.println(sb);
	}
}