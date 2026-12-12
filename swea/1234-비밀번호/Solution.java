import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		for (int tc = 1; tc <= 10; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			String str = st.nextToken();

			List<Character> list = new LinkedList<>();
			for (char c : str.toCharArray()) {
				list.add(c);
			}

			while (true) {
				boolean flag = true;
				for (int i = 1; i < list.size(); i++) {
					if (list.get(i - 1) == list.get(i)) {
						list.remove(i);
						list.remove(i - 1);
						flag = false;
						break;
					}
				}
				if (flag)
					break;
			}

			for (Character c : list) {
				sb.append(c);
			}
			sb.append('\n');

		}

		System.out.println(sb);
	}
}