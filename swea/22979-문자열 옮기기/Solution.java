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

			char[] cArr = br.readLine().toCharArray();
			int k = Integer.parseInt(br.readLine());

			int idx = 0;
			int len = cArr.length;
			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < k; i++) {
				int x = Integer.parseInt(st.nextToken());
				idx = (idx + len + x % len) % len;
			}

			for (int i = 0; i < cArr.length; i++) {
				sb.append(cArr[idx]);
				idx = (idx + 1 + len) % len;
			}

			sb.append('\n');
		}

		System.out.println(sb);
	}
}