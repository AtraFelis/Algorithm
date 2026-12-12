import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Solution {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		Map<String, Integer> map = new HashMap<>();
		map.put("0001101", 0);
		map.put("0011001", 1);
		map.put("0010011", 2);
		map.put("0111101", 3);
		map.put("0100011", 4);
		map.put("0110001", 5);
		map.put("0101111", 6);
		map.put("0111011", 7);
		map.put("0110111", 8);
		map.put("0001011", 9);

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			int m = Integer.parseInt(st.nextToken());

			char[] code = new char[56];

			boolean find = false;
			for (int i = 0; i < n; i++) {
				char[] nums = br.readLine().toCharArray();

				// 암호문 찾은 후 입력 날리기 용도
				if (find)
					continue;

				int end = m - 1;
				for (; end >= 0; end--) {
					if (nums[end] == '1') {
						find = true;
						break;
					}
				}
				
				for (int j = 55; j >= 0 && find; j--) {
					code[j] = nums[end--];
				}
			}

			StringBuilder sb2;
			int[] decryption = new int[8];
			for (int start = 0; start < 56; start += 7) {
				sb2 = new StringBuilder();
				for (int i = start; i < start + 7; i++) {
					sb2.append(code[i]);
				}
				decryption[start / 7] = map.get(sb2.toString());
			}

			int oddSum = 0, evenSum = 0;
			for (int i = 0; i < decryption.length; i++) {
				if ((i + 1) % 2 == 0) {
					evenSum += decryption[i];
				} else {
					oddSum += decryption[i];
				}
			}

			int ans = 0;
			if ((oddSum * 3 + evenSum) % 10 == 0) {
				ans = oddSum + evenSum;
			} else {
				ans = 0;
			}

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}