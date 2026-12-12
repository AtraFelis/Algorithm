import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());

        for (int tc = 1; tc <= T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            String dna = st.nextToken();
            
            int answer = 0;
            for (int i = 0; i < n; i++) {
                int at = 0;
                int cg = 0;

                for (int j = i; j < n; j++) {
                    char c = dna.charAt(j);

                    switch (c) {
                        case 'A': at++; break;
                        case 'T': at--; break;
                        case 'C': cg++; break;
                        case 'G': cg--; break;
                    }

                    if (at == 0 && cg == 0) {
                        answer++;
                    }
                }
            }         

//            System.out.println();
            sb.append(answer).append('\n');
        }

        System.out.print(sb);
    }
}

