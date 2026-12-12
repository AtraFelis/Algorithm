import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private static List<String> color = Arrays.asList("red", "orange", "yellow", "green", "blue", "purple");

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			st = new StringTokenizer(br.readLine());

			String S = st.nextToken();
			String T = st.nextToken();

			char ans = 'X';
			
			int sIdx = color.indexOf(S);
			int tIdx = color.indexOf(T);
			if (S.equals(T)) {
				ans = 'E';
			} else if((sIdx + 1) % 6 == tIdx || (sIdx + 5) % 6 == tIdx) {
				ans = 'A';
			} else if((sIdx + 3) %  6 == tIdx) {
				ans = 'C';
			}

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}