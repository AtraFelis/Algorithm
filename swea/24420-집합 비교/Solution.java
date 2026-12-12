import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			st = new StringTokenizer(br.readLine());

			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());

			Set<Integer> aSet = new HashSet<>();
			Set<Integer> bSet = new HashSet<>();
			
			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < a; i++) {
				aSet.add(Integer.parseInt(st.nextToken()));
			}

			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < b; i++) {
				bSet.add(Integer.parseInt(st.nextToken()));
			}

			char ans = '?';
			if(aSet.containsAll(bSet) && bSet.containsAll(aSet)) {
				ans = '=';
			} else if(aSet.containsAll(bSet)){
				ans = '>';
			} else if(bSet.containsAll(aSet)) {
				ans = '<';
			}
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}