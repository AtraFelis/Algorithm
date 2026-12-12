import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			String s = br.readLine();
			int[] num = new int[s.length()];
			int[] counting = new int[10];
			
			boolean check = true;
			for (int i = 0; i < s.length(); i++) {
				num[i] = s.charAt(i) - '0';
				counting[num[i]]++;
				
				if(counting[num[i]] > 2) {
					check = false;
				}
			}
			
			boolean[] visited = new boolean[s.length()];
			for (int i = 0; i < s.length() && check; i++) {
				if(visited[i])
					continue;
				
				int idx = i + num[i] + 1;
				if(idx >= s.length()) {
					check = false;
					break;
				}
				
				if(num[idx] != num[i]) {
					check = false;
					break;
				}
				
				visited[i] = true;
				visited[idx] = true;
			}
			
			
			sb.append(check ? "yes" : "no").append('\n');
		}
		
		System.out.println(sb);
	}
}