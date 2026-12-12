import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		for (int tc = 1; tc <= 10; tc++) {
			int t = Integer.parseInt(br.readLine());
			sb.append('#').append(t).append(' ');

			String word = br.readLine();
			String str = br.readLine();
			
			int ans = str.split(word).length - 1;
			
			// 맨 앞, 맨 끝에 있을 경우
			if(str.substring(0, word.length()).equals(word)) {
				ans++;
			}
			if(str.substring(str.length() - word.length()).equals(word)) {
				ans++;
			}
			
			sb.append(ans).append('\n');
			
		}
		
		System.out.println(sb);
	}
}