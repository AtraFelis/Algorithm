/*
 * 27007. 트리플렛 세기
 * 일반 투포인터 정도로는 시간 제한 때문에 해결 불가
 * -> 푸리에 연산을 활용해야 한다고 하는데, 이건 좀
*/
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static final int MAX_SIZE = 60_001;
	private static final int OFFSET = 30_000;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			// 1. A, C는 BOOLEAN으로 인덱스를 수로해서 저장 (총 6만, offset 3만 더해서 총 60001)
			int n = Integer.parseInt(br.readLine());
			st = new StringTokenizer(br.readLine());
			int[] A = new int[n];
			for (int i = 0; i < n; i++) {
				A[i] = Integer.parseInt(st.nextToken());
			}

			int m = Integer.parseInt(br.readLine());
			st = new StringTokenizer(br.readLine());
			int[] B = new int[m];
			for (int i = 0; i < m; i++) {
				// 처음부터 그냥 2배 해놓기
				B[i] = Integer.parseInt(st.nextToken()) * 2;
			}
			
			int k = Integer.parseInt(br.readLine());
			st = new StringTokenizer(br.readLine());
			boolean[] C = new boolean[MAX_SIZE];
			for (int i = 0; i < k; i++) {
				C[Integer.parseInt(st.nextToken()) + OFFSET] = true;
			}
			
			// 2. 2B - A를 고정하고, C에서 해당하는 값이 존재하는지만 검색 -> O(NM)
			int ans = 0;
			for (int b : B) {
			    for (int a : A) {
			        int c = b - a; // B에는 이미 2를 곱해 놓았음

			        if (c < -30000 || c > 30000) {
			            continue;
			        }

			        if (C[c + OFFSET]) {
			            ans++;
			        }
			    }
			}
			
			sb.append(ans).append('\n');
			
		}

		System.out.println(sb);
	}
}