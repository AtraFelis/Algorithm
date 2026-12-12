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
			
			String str = br.readLine();
			
			for (int i = 1; i <= 10; i++) {
				String substr = str.substring(0, i);
				String substr2 = str.substring(i, i * 2);
				
				if(substr.equals(substr2)) {
					sb.append(substr.length()).append('\n');
					break;
				}
			}
		}
		
		System.out.println(sb);
	}
}