import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
 * 1. N의 최댓값이 10^12이므로 long으로 선언
 * 2. 작은 수부터 나누면서 N의 위치 찾기
 * 	2-1. sqrt(n)까지만. 그 이상은 볼 필요 없음
 *  2-2. (x, y) (y, x) 두 개씩 나오지만, 거리는 같으므로 하나만 확인하면 됨.
 *  2-3. O(sqrt(N))
 * 3. (1 , 1)에서 이동하므로 ans = x - 1 + y - 1
 * 	3-1. N이 4라면, (1, 4) : 3 / (2, 2) : 2  
 */

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');
			
			long ans = Long.MAX_VALUE;
			long n = Long.parseLong(br.readLine());
			for(long i = 1; i <= n / i; i++) {
				if(n % i != 0)
					continue;
				
				long j = n / i;				
				ans = Math.min(ans, i + j - 2L);
			}
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}