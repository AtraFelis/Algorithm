import java.util.Scanner;

public class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StringBuilder sb = new StringBuilder();
		int t = sc.nextInt();
		
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');
			String str = sc.next();
			
			boolean isPalindrome = true;
			for (int i = 0; i <= i/2; i++) {
				if(str.charAt(i) != str.charAt(str.length() - i - 1)) {
					isPalindrome = false;
					break;
				}
			}
			
			sb.append(isPalindrome ? 1 : 0).append('\n');
		}
		System.out.println(sb);
		
		sc.close();
	}
}