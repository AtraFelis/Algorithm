import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			int m1 = Integer.parseInt(st.nextToken());
			int d1 = Integer.parseInt(st.nextToken());
			int m2 = Integer.parseInt(st.nextToken());
			int d2 = Integer.parseInt(st.nextToken());

			int date1 = toDate(m1, d1);
			int date2 = toDate(m2, d2);

			int ans = date2 - date1 + 1;

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}

	public static int toDate(int month, int date) {
		switch (month) {
		case 12:
			date += 30;
		case 11:
			date += 31;
		case 10:
			date += 30;
		case 9:
			date += 31; 
		case 8:
			date += 31;
		case 7:
			date += 30;
		case 6:
			date += 31;
		case 5:
			date += 30;
		case 4:
			date += 31; 
		case 3:
			date += 28;
		case 2:
			date += 31;
		case 1:
			break;
		}

		return date;
	}
}