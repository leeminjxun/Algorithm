package 백준.Graph.BFS;

import java.io.*;
import java.util.*;
/**
 * [실패 이유]
 *
 * BFS 에서 모든 경로가 같은 visited 배열을 사용하기때문,
 * 먼저 도착한 경로가 실패했던, 최소경로가 아니든 상관 없이, 경로가 있다면 다른 경로는 해당 경로에 접근하지 못한다.
 * 그렇기에 visited 배열을 2차원이 아닌 3차원으로 벽을 부술 수 있음 / 벽을 부술 수 없음 으로 나눠 한번 더 고려한다.
 * **/

public class BOJ_2206_벽부수고이동하기 {
    static int[] dr = {0, 0, -1, 1};
    static int[] dc = {-1, 1, 0, 0};

    static int N, M, min;

    static int[][] grid;
    static boolean[][][] visited;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        grid = new int[N][M];
        visited = new boolean[N][M][2];

        for(int i = 0; i < N; i++) {
            String s = br.readLine();
            for(int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(String.valueOf(s.charAt(j)));
            }
        }

        min = Integer.MAX_VALUE;

        BFS(0, 0);

        System.out.println(min == Integer.MAX_VALUE ? -1 : min);
    }

    static void BFS(int sr, int sc) {
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {sr, sc, 1, 1});

        visited[sr][sc][1] = true;

        while(!queue.isEmpty()) {
            int[] cur = queue.poll();
            int cr = cur[0];
            int cc = cur[1];
            int wall = cur[2];
            int cnt = cur[3];

            if(cnt >= min) continue;

            if(cr == N - 1 && cc == M - 1) {
                min = Math.min(min, cnt);

                continue;
            }

            for(int dir = 0; dir < 4; dir++) {
                int nr = cr + dr[dir];
                int nc = cc + dc[dir];

                if(nr < 0 || nr >= N || nc < 0 || nc >= M) continue;

                if(grid[nr][nc] == 0) {
                    if(visited[nr][nc][wall]) continue;

                    visited[nr][nc][wall] = true;
                    queue.add(new int[] {nr, nc, wall, cnt + 1});
                } else if(wall == 1) {
                    if(visited[nr][nc][0]) continue;

                    visited[nr][nc][0] = true;
                    queue.add(new int[] {nr, nc, 0, cnt + 1});
                }
            }
        }
    }
}
