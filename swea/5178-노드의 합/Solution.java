import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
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
			int l = Integer.parseInt(st.nextToken());

			// 마지막 노드의 오른쪽 리프노드가 null이 될 수도 있음
			int[] tree = new int[n + 2];

			for (int i = 0; i < m; i++) {
				st = new StringTokenizer(br.readLine());
				int num = Integer.parseInt(st.nextToken());
				int value = Integer.parseInt(st.nextToken());
				tree[num] = value;
			}

			for (int i = n / 2; i >= 1; i--) {
				tree[i] = tree[i * 2] + tree[i * 2 + 1];
			}

			sb.append(tree[l]).append('\n');
		}

		System.out.println(sb);
	}
}