import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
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
			int m = Integer.parseInt(st.nextToken());

			int[] parkingFee = new int[n + 1];
			for (int i = 1; i <= n; i++) {
				parkingFee[i] = Integer.parseInt(br.readLine());
			}

			int[] carWeight = new int[m + 1];
			for (int i = 1; i <= m; i++) {
				carWeight[i] = Integer.parseInt(br.readLine());
			}

			int[] order = new int[m * 2];
			for (int i = 0; i < 2 * m; i++) {
				order[i] = Integer.parseInt(br.readLine());
			}

			int ans = 0;
			int[] parked = new int[n + 1];
			Queue<Integer> q = new ArrayDeque<>();
			for (int i = 0; i < 2 * m; i++) {
				if (order[i] < 0) {
					int leftCar = order[i] * -1;

					for (int j = 1; j <= n; j++) {
						if (parked[j] == leftCar) {
							parked[j] = 0;
							break;
						}
					}
				} else {
					q.add(order[i]);
				}
				
				if(q.isEmpty())
					continue;

				// 빈 자리 확인
				int idx = 0;
				for (int j = 1; j <= n; j++) {
					if (parked[j] == 0) {
						idx = j;
						break;
					}
				}

				if (idx != 0) {
					int carI = q.remove();
					parked[idx] = carI;
					ans += carWeight[carI] * parkingFee[idx];
				}
			}
			sb.append(ans).append('\n');
		}
		System.out.println(sb);
	}
}
