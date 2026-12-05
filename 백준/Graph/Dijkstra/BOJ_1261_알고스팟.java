package 백준.Graph.Dijkstra;

import java.io.*;
import java.util.*;

public class BOJ_1261_알고스팟 {
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    static int N, M, res;

    static int[][] grid, dist;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());

        grid = new int[N][M];

        for(int i = 0; i < N; i++) {
            String s = br.readLine();
            for(int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(String.valueOf(s.charAt(j)));
            }
        }

        System.out.print(dijkstra());
    }

    // 벽을 깬 최소 횟수
    static int dijkstra() {
        dist = new int[N][M];

        for(int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);

        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> {
            return a[2] - b[2];
        });
        queue.add(new int[] {0, 0, 0});

        dist[0][0] = 0;

        while(!queue.isEmpty()) {
            int[] cur = queue.poll();

            int cr = cur[0], cc = cur[1], cnt = cur[2];

            if(cr == N - 1 && cc == M - 1) {
                return cnt;
            }

            for(int dir = 0; dir < 4; dir++) {
                int nr = cr + dr[dir];
                int nc = cc + dc[dir];

                if(nr < 0 || nr >= N || nc < 0 || nc >= M) continue;

                if(grid[nr][nc] == 1 && dist[nr][nc] > cnt + 1) {
                    dist[nr][nc] = cnt + 1;
                    queue.add(new int[] {nr, nc, cnt + 1});
                } else if(grid[nr][nc] == 0 && dist[nr][nc] > cnt){
                    dist[nr][nc] = cnt;
                    queue.add(new int[] {nr, nc, cnt});
                }
            }
        }

        return -1;
    }
}
