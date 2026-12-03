package 백준.Graph.BFS;

import java.io.*;
import java.util.*;

public class BOJ_2146_다리만들기 {
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    static int N, res;

    static int[][] grid;
    static boolean[][] visited;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());

        grid = new int[N][N];
        visited = new boolean[N][N];

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for(int j = 0; j < N; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken()) == 1 ? -1 : 0;
            }
        }

        int num = 1;

        for(int i = 0; i < N; i++) {
            for(int j = 0; j < N; j++) {
                if(grid[i][j] == -1) BFS(i, j, num++);
            }
        }

        res = Integer.MAX_VALUE;

        for(int i = 1; i < num; i++) link(i);

        System.out.println(res == Integer.MAX_VALUE ? -1 : res);

    }

    static void BFS(int r, int c, int num) {
        grid[r][c] = num;
        visited[r][c] = true;

        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {r, c});

        while(!queue.isEmpty()) {
            int[] cur = queue.poll();

            int cr = cur[0], cc = cur[1];

            for(int dir = 0; dir < 4; dir++) {
                int nr = cr + dr[dir], nc = cc + dc[dir];

                if(nr < 0 || nr >= N || nc < 0 || nc >= N) continue;
                if(visited[nr][nc] || grid[nr][nc] == 0) continue;

                grid[nr][nc] = num;
                visited[nr][nc] = true;

                queue.add(new int[] {nr, nc});
            }
        }
    }

    static void link(int current) {

        boolean[][] seen = new boolean[N][N];
        Deque<int[]> queue = new ArrayDeque<>();

        for(int i = 0; i < N; i++)
            for(int j = 0; j < N; j++) {
                if(grid[i][j] == current) {
                    seen[i][j] = true;
                    queue.add(new int[] {i, j, 0});
                }
            }

        while(!queue.isEmpty()) {
            int[] cur = queue.poll();
            int cr = cur[0], cc = cur[1], cnt = cur[2];

            // 최적화
            if(cnt >= res) return;

            for(int dir = 0; dir < 4; dir++) {
                int nr = cr + dr[dir];
                int nc = cc + dc[dir];

                if(nr < 0 || nr >= N || nc < 0 || nc >= N || seen[nr][nc]) continue;

                if(grid[nr][nc] != 0) {
                    res = Math.min(res, cnt);

                    return;
                }

                seen[nr][nc] = true;
                queue.add(new int[] {nr, nc, cnt + 1});
            }
        }

    }
}
