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
			
			String str = br.readLine();
			Set<String> set = new HashSet<>();
			
			for (int i = 0; i < str.length(); i += 3) {
				String card = str.substring(i, i + 3);
				if(!set.add(card)) {
					set.clear(); // 밑의 개수 세는 로직 안 들어가도록 초기화
					break;
				}
			}
			
			int sCnt = 0, dCnt = 0, hCnt = 0, cCnt = 0;
			for (String card : set) {
				char pattern = card.charAt(0);
				switch(pattern) {
					case 'S': sCnt++; break;
					case 'D': dCnt++; break;
					case 'H': hCnt++; break;
					case 'C': cCnt++; break;
				}
			}
			
			if(set.size() != 0) {
				sb.append(13 - sCnt).append(' ');
				sb.append(13 - dCnt).append(' ');
				sb.append(13 - hCnt).append(' ');
				sb.append(13 - cCnt);
			} else {
				sb.append("ERROR");
			}
			
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}