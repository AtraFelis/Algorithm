import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Solution {
    private static int[] uf;

    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= T; tc++) {
            st = new StringTokenizer(br.readLine());
            int V = Integer.parseInt(st.nextToken());
            int E = Integer.parseInt(st.nextToken());

            uf = new int[V + 1];
            for (int i = 0; i <= V; i++) {
                uf[i] = i;
            }

            int[][] edges = new int[E][3];
            for (int i = 0; i < E; i++) {
                st = new StringTokenizer(br.readLine());

                edges[i][0] = Integer.parseInt(st.nextToken());
                edges[i][1] = Integer.parseInt(st.nextToken());
                edges[i][2] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(edges, (e1, e2) -> Integer.compare(e1[2], e2[2]));

            long ans = 0;
            int selected = 0;
            for (int i = 0; i < E; i++) {
                int a = edges[i][0];
                int b = edges[i][1];
                int w = edges[i][2];

                if (find(a) == find(b))
                    continue;

                union(a, b);
                ans += w;

                if (++selected == V - 1)
                    break;
            }
            sb.append('#').append(tc).append(' ').append(ans).append('\n');
        }

        System.out.println(sb);
    }

    private static void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        uf[rootA] = rootB;
    }

    private static int find(int a) {
        if (uf[a] == a)
            return a;
        int root = find(a);
        uf[a] = root;
        return root;
    }
}