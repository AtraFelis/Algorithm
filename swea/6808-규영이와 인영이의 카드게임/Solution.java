import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	private static final int N = 9;
	private static final int MAX_SCORE = 171;
	private static final int FULL_MASK = (1 << N) - 1;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());

		for (int tc = 1; tc <= t; tc++) {
			StringTokenizer st = new StringTokenizer(br.readLine());

			int[] kyuyoung = new int[N];
			int[] inyoung = new int[N];
			boolean[] used = new boolean[19];

			for (int i = 0; i < N; i++) {
				kyuyoung[i] = Integer.parseInt(st.nextToken());
				used[kyuyoung[i]] = true;
			}

			for (int i = 1, j = 0; i <= 18; i++) {
				if (!used[i]) {
					inyoung[j++] = i;
				}
			}

			// mask -> 인영이가 낸 카드의 조합 (순서 상관 없음)
			// score -> 그 조합일 때 얻은 규영이의 점수
			// dp[mask][score] = 해당 상태에 도달하는 경우의 수
			int[][] dp = new int[1 << N][MAX_SCORE + 1];

			// 아무 카드도 사용하지 않았고, 획득 점수는 0
			dp[0][0] = 1;

			for (int mask = 0; mask < (1 << N); mask++) {
				
				// 해당 mask에 존재하는 1의 개수 -> 인영이가 사용한 카드
				int depth = Integer.bitCount(mask);

				if (depth == N)
					continue;

				for (int score = 0; score <= MAX_SCORE; score++) {
					int count = dp[mask][score];

					if (count == 0)
						continue;

					for (int i = 0; i < N; i++) {
						// 이미 사용한 카드
						if ((mask & (1 << i)) != 0)
							continue;

						int nextMask = mask | (1 << i);
						int nextScore = score;

						if (kyuyoung[depth] > inyoung[i]) {
							nextScore += kyuyoung[depth] + inyoung[i];
						}

						dp[nextMask][nextScore] += count;
					}
				}
			}

			int win = 0;
			int lose = 0;

			for (int score = 0; score <= MAX_SCORE; score++) {
				if (score > 85) {
					win += dp[FULL_MASK][score];
				} else {
					lose += dp[FULL_MASK][score];
				}
			}

			sb.append('#').append(tc).append(' ').append(win).append(' ').append(lose).append('\n');
		}

		System.out.print(sb);
	}
}

/*
 * import java.io.BufferedReader; import java.io.IOException; import
 * java.io.InputStreamReader; import java.util.StringTokenizer;
 * 
 * public class Solution {
 * 
 * // 이 점수 넘으면 반드시 이김 private static final int winningScore = 85; private static
 * final int numberOfCases = 362_880; // 0! ~ 9! private static final int[]
 * factorial = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880};
 * 
 * // 약 3600만회 연산 -> 6초면 가능할듯 private static int[] kyuyoung; private static
 * int[] inyoung;
 * 
 * private static boolean[] used;; private static int win, sum;
 * 
 * 
 * public static void main(String[] args) throws IOException { BufferedReader br
 * = new BufferedReader(new InputStreamReader(System.in)); StringBuilder sb =
 * new StringBuilder(); StringTokenizer st;
 * 
 * int t = Integer.parseInt(br.readLine()); for (int tc = 1; tc <= t; tc++) {
 * sb.append('#').append(tc).append(' ');
 * 
 * st = new StringTokenizer(br.readLine());
 * 
 * kyuyoung = new int[9]; inyoung = new int[9]; used = new boolean[19]; for (int
 * i = 0; i < 9; i++) { kyuyoung[i] = Integer.parseInt(st.nextToken());
 * used[kyuyoung[i]] = true; } for (int i = 1, j = 0; i <= 18; i++) {
 * if(!used[i]) inyoung[j++] = i; }
 * 
 * win = 0; sum = 0; backtracking(0, 0); sb.append(win).append('
 * ').append(numberOfCases - win).append('\n'); }
 * 
 * System.out.println(sb); } private static void backtracking(int depth, int
 * sum) { if (sum > winningScore) { win += factorial[9 - depth]; return; }
 * 
 * if (depth == 9) { return; }
 * 
 * for (int i = 0; i < 9; i++) { int inyoungCard = inyoung[i];
 * 
 * if (used[inyoungCard]) { continue; }
 * 
 * used[inyoungCard] = true;
 * 
 * int nextSum = sum;
 * 
 * if (inyoungCard < kyuyoung[depth]) { nextSum += inyoungCard +
 * kyuyoung[depth]; }
 * 
 * backtracking(depth + 1, nextSum);
 * 
 * used[inyoungCard] = false; } } }
 */