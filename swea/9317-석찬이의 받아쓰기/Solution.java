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
			
			int n = Integer.parseInt(br.readLine());
			char[] str = br.readLine().toCharArray();
			char[] copy = br.readLine().toCharArray();

			int ans = 0;
			for (int i = 0; i < n; i++) {
				if(str[i] == copy[i])
					ans++;
			}
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}