import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private static int[] arr;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			int n = Integer.parseInt(br.readLine());
			arr = new int[n];

			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
				arr[i] = Integer.parseInt(st.nextToken());
			}

			int[] nums = new int[n * (n - 1) / 2];
			int idx = 0;
			for (int i = 0; i < n - 1; i++) {
				for (int j = i + 1; j < n; j++) {
					nums[idx++] = arr[i] * arr[j];
				}
			}

			Arrays.sort(nums);

			int ans = -1;
			for (int i = nums.length - 1; i >= 0; i--) {
				if (nums[i] == 0)
					continue;

				if (check(nums[i])) {
					ans = nums[i];
					break;
				}
			}

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}

	private static boolean check(int num) {
	    int prev = 10;

	    while (num > 0) {
	        int digit = num % 10;

	        if (digit > prev) {
	            return false;
	        }

	        prev = digit;
	        num /= 10;
	    }

	    return true;
	}
}