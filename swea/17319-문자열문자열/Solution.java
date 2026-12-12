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
			String str = br.readLine();

			String sub1 = str.substring(0, n / 2);
			String sub2 = str.substring(n / 2);

			if (sub1.equals(sub2))
				sb.append("Yes");
			else
				sb.append("No");

			sb.append('\n');
		}

		System.out.println(sb);
	}
}
