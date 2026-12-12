import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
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
			int n = Integer.parseInt(st.nextToken());
			int k = Integer.parseInt(st.nextToken());

			int[][] score = new int[n][2];
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				int mid = Integer.parseInt(st.nextToken());
				int fin = Integer.parseInt(st.nextToken());
				int subject = Integer.parseInt(st.nextToken());

				score[i][0] = i + 1;
				score[i][1] = mid * 35 + fin * 45 + subject * 20; // 굳이 소수 안 만들어도 줄 세우기는 가능
			}

			Arrays.sort(score, (s1, s2) -> s2[1] - s1[1]);
			String[] grade = { "A+", "A0", "A-", "B+", "B0", "B-", "C+", "C0", "C-", "D0" };

			for (int i = 0; i < n; i++) {
				if (score[i][0] == k) {
					sb.append(grade[i / (n / 10)]).append('\n');
					break;
				}
			}
		}

		System.out.println(sb);
	}
}