import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			int n = Integer.parseInt(br.readLine());
			
			int[] nums = {2, 3, 5, 7, 11};
			
			for (int i : nums) {
				int exp = 0;
				while(n % i == 0) {
					exp++;
					n /= i;
				}
				
				sb.append(exp).append(' ');
			}
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}