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
			
			String[] str = new String[5];
			int maxLen = 0;
			for (int i = 0; i < 5; i++) {
				str[i] = br.readLine();
				maxLen = Math.max(maxLen, str[i].length());
			}
			
			for (int i = 0; i < maxLen; i++) {
				for (int j = 0; j < 5; j++) {
					if(str[j].length() > i) {
						sb.append(str[j].charAt(i));
					}
				}
			}
			
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}