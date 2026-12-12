import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		for (int tc = 1; tc <= 10; tc++) {
			sb.append('#').append(tc).append(' ');

			int n = Integer.parseInt(br.readLine());

			List<Integer> secret = new ArrayList<>();
			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
				secret.add(Integer.parseInt(st.nextToken()));
			}
			
			// 남은 입력 날리면서 명령어 개수 입력받기
			st = new StringTokenizer(br.readLine());
			int cmdCnt = Integer.parseInt(st.nextToken());

			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < cmdCnt; i++) {				
				st.nextToken(); // I 입력 날리기
				int x = Integer.parseInt(st.nextToken());
				int y = Integer.parseInt(st.nextToken());

				for (int j = x; j < x + y; j++) {
					secret.add(j, Integer.parseInt(st.nextToken()));
				}
			}

			for (int i = 0; i < 10; i++) {
				sb.append(secret.get(i)).append(' ');
			}

			sb.append('\n');
		}

		System.out.println(sb);
	}
}