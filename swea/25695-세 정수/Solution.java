import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			st = new StringTokenizer(br.readLine());

			int x = Integer.parseInt(st.nextToken()); // a b
			int y = Integer.parseInt(st.nextToken()); // b c
			int z = Integer.parseInt(st.nextToken()); // a c

			int a = -1, b = -1, c = -1;

			boolean check = false;
			if (x == y && x == z && x == z) {
				check = true;
				a = x;
				b = x;
				c = x;
			}

			if (!check && x == y && x > z) {
				// a = c > b -> 이 경우는 x = y = z와 동일하므로 이미 확인됨
				// b > a, c
				// x < z면 불가능
				b = x;
				a = z;
				c = z;
				check = true;
			}

			if (!check && y == z && y > x) {
				c = y;
				a = x;
				b = x;
				check = true;
			}
			
			if (!check && x == z && x > y) {
				a = x;
				b = y;
				c = y;
				check = true;
			}
			
			if(check) {
				sb.append(a).append(' ');
				sb.append(b).append(' ');
				sb.append(c).append('\n');
			} else {
				sb.append(-1).append(' ');
				sb.append(-1).append(' ');
				sb.append(-1).append('\n');
			}
		}
		
		System.out.println(sb);
	}
}