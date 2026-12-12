import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int tc = Integer.parseInt(br.readLine());
		for (int testCase = 1; testCase <= tc; testCase++) {
			sb.append('#').append(testCase).append(' ');

			st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			int t = Integer.parseInt(st.nextToken());
			int p = Integer.parseInt(st.nextToken());

			int[][] arr = new int[n + 1][t];
			for (int i = 1; i <= n; i++) {
				st = new StringTokenizer(br.readLine());
				for (int j = 0; j < t; j++) {
					arr[i][j] = Integer.parseInt(st.nextToken());
				}
			}

			int[] problem = new int[t + 1]; // 문제 당 배점
			for (int i = 1; i <= n; i++) {
				for (int j = 0; j < t; j++) {
					if (arr[i][j] == 0)
						problem[j]++;
				}
			}

			int[] score = new int[n + 1]; // 학생별 점수
			int[] cnt = new int[n + 1]; // 각 학생별 풀이한 문제 수
			for (int i = 1; i <= n; i++) {
				for (int j = 0; j < t; j++) {
					if(arr[i][j] == 1) {
						score[i] += problem[j];
						cnt[i]++; // 해결한 문제 수 기록
					}
				}
			}

			int a = 0; // 자신보다 많은 점수를 획득한 참가자의 수
			int b = 0; // 자신과 같은 점수를 획득하였지만 더 많은 문제를 푼 참가자의 수
			int c = 0; // 자신과 같은 점수를 획득하고 같은 수의 문제를 풀었지만 번호가 더 작은 참가자의 수
			for (int i = 1; i <= n; i++) {
				if (score[p] < score[i]) {
					a++;
				}

				if (p != i && score[p] == score[i] && cnt[p] < cnt[i]) {
					b++;
				}
				
				if(score[p] == score[i] && cnt[p] == cnt[i] && i < p) {
					c++;
				}
			}
			
			int rank = a + b + c + 1;
			sb.append(score[p]).append(' ').append(rank).append('\n');
		}
		
		System.out.println(sb);
	}
}
