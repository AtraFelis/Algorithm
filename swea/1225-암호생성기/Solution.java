import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		for (int tc = 1; tc <= 10; tc++) {
			int t = Integer.parseInt(br.readLine());
			sb.append('#').append(t).append(' ');

			st = new StringTokenizer(br.readLine());
			int[] arr = new int[8];
			for (int i = 0; i < arr.length; i++) {
				arr[i] = Integer.parseInt(st.nextToken());
			}

			int value = 1;
			int idx = 0;
			while (true) {
				arr[idx] -= value;
				if (arr[idx] <= 0) {
					arr[idx] = 0;
					break;
				}

				if (++idx == 8)
					idx = 0;
				if (++value == 6)
					value = 1;
			}


			for (int i = idx + 1; i < arr.length; i++) {
				sb.append(arr[i]).append(' ');
			}

			for (int i = 0; i <= idx; i++) {
				sb.append(arr[i]).append(' ');
			}

			sb.append('\n');
		}

		System.out.println(sb);
	}
}