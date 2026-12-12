import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			int A = Integer.parseInt(st.nextToken());
			int B = Integer.parseInt(st.nextToken());

			int ans = 0;
			for (int i = 1; i <= Math.sqrt(B); i++) {
				int pow = i * i;
				if (pow < A)
					continue;

				if (isPalindrome(i) && isPalindrome(pow)) {
					ans++;
				}
			}

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}

	private static boolean isPalindrome(int num) {
		List<Integer> list = new ArrayList<>();
		while (num > 0) {
			list.add(num % 10);
			num /= 10;
		}

		int start = 0;
		int end = list.size() - 1;

		while (start < end) {
			// 회문이 아니면 false
			if (list.get(start++) != list.get(end--)) {
				return false;
			}
		}
		return true;
	}
	
}