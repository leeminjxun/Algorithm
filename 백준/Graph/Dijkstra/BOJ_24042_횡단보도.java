package 백준.Graph.Dijkstra;

import java.io.*;
import java.util.*;

public class BOJ_24042_횡단보도 {
    static int N, M;
    static List<int[]>[] adjList;

    // 1번 지역에서 N번 지역으로 가는 최소 시간을 구한다.
    // 모든 지역의 횡단보도는 직, 간접적으로 연결되어 있다.

    // 첫 번째 줄에는 지역의 수 N, 횡단보도의 주기 M 이 공백으로 구분되어 주어진다.

    // 두 번째 줄부터 M 개의 줄 중 1+i 번째 줄에는 i, M+i, 2M+i, 3M+i, ... 분에 시작해서
    // 1분동안 파란불이 들어오는 횡단보도의 두 끝점 Ai, Bi가 공백으로 주어진다.
    // -> 이는 모든 횡단보도의 주기가 반복된다는 의미
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken()); M = Integer.parseInt(st.nextToken());

        adjList = new ArrayList[N + 1];
        for(int i = 1; i <= N; i++) adjList[i] = new ArrayList<>();

        for(int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            adjList[a].add(new int[] {b, i});
            adjList[b].add(new int[] {a, i});
        }

        System.out.print(dijkstra());

    }

    // 다익스트라 를 이용해 모든 주기에 현재 지역에서 횡단보도를 건널 수 있는 경우를 전부 우선순위 Queue 에 넣는다.
    // 최소 시간을 구해야하므로, 우선순위 queue 는 시간이 작은 순으로 정렬한다.
    // 목적 지역인 N 에 도달했을 때, 시간을 return 한다. 나머지 경우는 없어도 된다.
    // 다른 경로에서 같은 지역에 도달한 경우는 최소시간을 비교하여 dist 에 저장한다.
    static long dijkstra() {
        long[] dist = new long[N + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        dist[1] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.add(new long[] {1, 0});

        while(!pq.isEmpty()) {
            long[] cur = pq.poll();

            int u = (int) cur[0];
            long time = cur[1];

            if(time > dist[u]) continue;

            if(u == N) return time;

            for(int[] e : adjList[u]) {
                int v = e[0];
                int start = e[1];

                // 현재 시간(time) 에서 초록불이 되는 시간(start) 까지 얼마나 기다리는지 계산한다.
                long wait = ((start - time) % M + M) % M;
                long arrive = time + wait + 1;

                if(arrive < dist[v]) {
                    dist[v] = arrive;
                    pq.add(new long[] {v, arrive});
                }
            }


        }

        return -1;
    }
}
