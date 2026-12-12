import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			String str = br.readLine();
			boolean[] check = new boolean[4];

			for (char c : str.toCharArray()) {
				switch (c) {
				case 'N':
					check[0] = true;
					break;
				case 'S':
					check[1] = true;
					break;
				case 'E':
					check[2] = true;
					break;
				case 'W':
					check[3] = true;
					break;
				}
			}

			if (!(check[0] ^ check[1]) && !(check[2] ^ check[3])) {
				sb.append("Yes");
			} else {
				sb.append("No");
			}
			sb.append('\n');
		}
		System.out.println(sb);
	}
}