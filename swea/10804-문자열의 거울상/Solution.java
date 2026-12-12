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
			
			char[] cs = br.readLine().toCharArray();
			for (int i = cs.length - 1; i >= 0; i--) {
				if(cs[i] == 'b') sb.append('d');
				else if (cs[i] == 'd') sb.append('b');
				else if (cs[i] == 'p') sb.append('q');
				else if (cs[i] == 'q') sb.append('p');
			}

			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}