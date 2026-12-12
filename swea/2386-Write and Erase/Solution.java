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
			
			Set<Integer> set = new HashSet<>();			
			int n = Integer.parseInt(br.readLine());
			for (int i = 0; i < n; i++) {
				int num = Integer.parseInt(br.readLine());
				if(!set.add(num)) {
					set.remove(num);
				}
			}
			
			sb.append(set.size()).append('\n');
		}
		
		System.out.println(sb);
	}
}