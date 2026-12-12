import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');
			
			int n = Integer.parseInt(br.readLine());
			
			Set<Integer> set = new HashSet<>();

			int cnt = 0;
			while(true) {
				cnt++;
				int tmp = n * cnt;
				
				while(tmp > 0) {
					set.add(tmp % 10);
					tmp /= 10;
				}
				
				if(set.size() == 10) {
					break;
				}
			}
			
			sb.append(n * cnt).append('\n');
		}
		
		System.out.println(sb);
	}
}