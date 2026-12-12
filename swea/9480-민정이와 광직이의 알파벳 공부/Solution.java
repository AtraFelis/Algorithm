import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Solution {
	private static char[][] words;
	private static Set<Character> set = new HashSet<>();
	private static int ans = 0;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			int n = Integer.parseInt(br.readLine());

			words = new char[n][];
			for (int i = 0; i < n; i++) {
				words[i] = br.readLine().toCharArray();
			}

			ans = 0;
			// backtracking 조합 : O(2^N) N <= 15
			backtracking(0);

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}

	private static void backtracking(int idx) {
		if (set.size() == 26) {
			ans++;
		}

		for (int i = idx; i < words.length; i++) {
			char[] checked = new char[words[i].length];
			for (int j = 0; j < words[i].length; j++) {
				if (set.add(words[i][j])) {
					checked[j] = words[i][j];
				}
			}

			backtracking(i + 1);

			for (char c : checked) {
				set.remove(c);
			}
		}
	}
}