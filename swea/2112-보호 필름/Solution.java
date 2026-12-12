import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static int d;
	private static int w;
	private static int k;
	private static int ans;
	private static int[] film;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			d = Integer.parseInt(st.nextToken());
			w = Integer.parseInt(st.nextToken());
			k = Integer.parseInt(st.nextToken());

			film = new int[d];
			for (int i = 0; i < d; i++) {
				st = new StringTokenizer(br.readLine());
				for (int j = 0; j < w; j++) {
					film[i] <<= 1;
					film[i] += Integer.parseInt(st.nextToken());
				}
			}

			ans = k;
			backtracking(0, 0);
			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}

	private static void backtracking(int start, int depth) {
	    if (depth >= ans) {
	        return;
	    }
		if (canPass()) {
			ans = Math.min(ans, depth);
			return;
		}

		for (int i = start; i < d; i++) {
			int original = film[i];

			film[i] = (1 << w) - 1;
			backtracking(i + 1, depth + 1);

			film[i] = 0;
			backtracking(i + 1, depth + 1);

			// 복구
			film[i] = original;
		}

	}

	private static boolean canPass() {
		int fullMask = (1 << w) - 1;
		int passed = 0;

		// 연속된 K개 행의 시작 위치
		for (int start = 0; start <= d - k; start++) {
			int ones = fullMask;
			int zeros = fullMask;

			// K개 행의 비트를 동시에 검사
			for (int i = start; i < start + k; i++) {
				ones &= film[i];
				zeros &= ~film[i];
			}

			// 해당 구간에서 합격하는 열을 누적
			passed |= ones | zeros;

			// 모든 열이 합격했다면 종료
			if (passed == fullMask) {
				return true;
			}
		}

		return false;
	}
}

/*
 * 후보 1. 최대한 가지치기 하면서, 백트래킹으로 모든 조합 찾아서 완탐하기 작은 수부터 -> 통과하면 조기 종료
 * 
 * 최악의 경우 D = 13 -> 2^13 = 8192 * 2(A약품, B 약품) / 검사 통과했는지 확인하는 거 O(DW)
 * 
 * 후보 2. 막관리를 비트마스크로
 * 
 */