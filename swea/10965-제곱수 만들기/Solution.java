import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// 거듭제곱이 아니라 '완전제곱수'를 구하는 문제.
// 문제가 잘못 작성되어 있음
public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			int A = Integer.parseInt(br.readLine());
			int ans = 1;
			
			for (int i = 2; i <= A / i; i++) {
				int cnt = 0;
				// A가 i로 나누어 떨어지는 동안
				while (A % i == 0) {
					A /= i;
					cnt++;
				}
				
				if(cnt % 2 == 1)
					ans *= i;
			}
			
			// A가 소수였을 경우
            if (A > 1) {
                ans *= A;
            }

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}