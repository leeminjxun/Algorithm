package 백준.Graph.BFS;

import java.io.*;
import java.util.*;

public class BOJ_1926_그림 {
    static int[] dr = {0, 0, -1, 1};
    static int[] dc = {-1, 1, 0, 0};

    static int N, M, max, count;

    static int[][] grid;
    static boolean[][] visited;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        grid = new int[N][M];
        visited = new boolean[N][M];

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        max = 0;
        count = 0;

        for(int i = 0; i < N; i++)
            for(int j = 0; j < M; j++) {
                if(grid[i][j] == 1 && !visited[i][j]) {
                    BFS(i, j);
                    count++;
                }
            }

        System.out.println(count);
        System.out.println(max);
    }

    static void BFS(int r, int c) {
        int cnt = 0;

        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {r, c});

        visited[r][c] = true;
        cnt++;

        while(!queue.isEmpty()) {
            int[] cur = queue.poll();

            int cr = cur[0];
            int cc = cur[1];

            for(int dir = 0; dir < 4; dir++) {
                int nr = cr + dr[dir];
                int nc = cc + dc[dir];

                if(nr < 0 || nr >= N || nc < 0 || nc >= M) continue;
                if(visited[nr][nc] || grid[nr][nc] == 0) continue;

                queue.add(new int[] {nr, nc});

                visited[nr][nc] = true;
                cnt++;
            }
        }

        max = Math.max(max, cnt);
    }
}