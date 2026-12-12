import java.util.Scanner;

public class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StringBuilder sb = new StringBuilder();

		int t = sc.nextInt();
		sc.nextLine();
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			String base64 = sc.nextLine();
			for (int i = 0; i < base64.length(); i += 4) {
				char[] bits = new char[4];
				for (int j = 0; j < bits.length; j++) {
					char c = base64.charAt(i + j);
					if (c >= 'A' && c <= 'Z') {
						bits[j] = (char) (c - 'A');
					} else if (c >= 'a' && c <= 'z') {
						bits[j] = (char) (c - 'a' + 26);
					} else if (c >= '0' && c <= '9') {
						bits[j] = (char) (c - '0' + 52);
					} else if (c == '+') {
						bits[j] = (char) 62;
					} else if (c == '/') {
						bits[j] = (char) 63;
					}
				}

				char c1 = (char) ((bits[0] << 2) | (bits[1] >>> 4));
				char c2 = (char) (((bits[1]) << 4) | (bits[2] >>> 2));
				char c3 = (char) (((bits[2]) << 6) | bits[3]);

				sb.append(c1).append(c2).append(c3);
			}
			sb.append('\n');
		}
		System.out.println(sb);
		sc.close();
	}
}