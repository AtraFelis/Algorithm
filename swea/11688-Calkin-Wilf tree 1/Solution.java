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

			char[] dirs = br.readLine().toCharArray();

			int[] node = { 1, 1 };
			for (char dir : dirs) {
				if (dir == 'L') {
					node = new int[] { node[0], node[0] + node[1] };
				} else {
					node = new int[] { node[0] + node[1], node[1] };
				}
			}

			sb.append(node[0]).append(' ').append(node[1]).append('\n');
		}

		System.out.println(sb);
	}
}