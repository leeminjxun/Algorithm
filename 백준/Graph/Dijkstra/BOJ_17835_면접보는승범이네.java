package 백준.Graph.Dijkstra;

import java.io.*;
import java.util.*;

public class BOJ_17835_면접보는승범이네 {
    static int N, M, K;

    static boolean[] target;

    static List<int[]>[] adj;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        adj = new ArrayList[N + 1];
        for(int i = 1; i <= N; i++) {
            adj[i] = new ArrayList<>();
        }

        for(int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            adj[v].add(new int[] {u, c});
        }

        long[] dist = new long[N + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < K; i++) {
            int t = Integer.parseInt(st.nextToken());
            dist[t] = 0;
            pq.add(new long[] {t, 0});
        }

        while(!pq.isEmpty()) {
            long[] cur = pq.poll();
            int u = (int) cur[0];
            long d = cur[1];

            if(d > dist[u]) continue;

            for(int[] e : adj[u]) {
                int v = e[0], c = e[1];

                if(d + c < dist[v]) {
                    dist[v] = d + c;
                    pq.add(new long[] {v, d + c});
                }
            }

        }

        int cityNum = 0;
        long max = -1;
        for(int i = 1; i <= N; i++) {
            if(dist[i] > max){
                max = dist[i];
                cityNum = i;
            }
        }

        System.out.println(cityNum);
        System.out.println(max);
    }
}
