package 백준.BackTracking.Gold;

import java.io.*;
import java.util.*;

public class BOJ_18809_Gaaaaaaaaaarden {
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    static int N, M, G, R, res;
    static int[][] grid;

    static ArrayList<int[]> cells;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        G = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());

        grid = new int[N][M];

        // 배양액을 뿌릴 수 있는 위치
        cells = new ArrayList<>();

        for(int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());

                if(grid[i][j] == 2) cells.add(new int[] {i, j});
            }
        }

        res = 0;

        DFS(0, 0, 0);

        System.out.println(res);

    }

    static void DFS(int depth, int gCnt, int rCnt) {
        // 가지치기
        if(cells.size() - depth < (G - gCnt) + (R - rCnt)) return;

        if(depth == cells.size()) {
            if(gCnt == G && rCnt == R) res = Math.max(res, BFS());
            return ;
        }

        int row = cells.get(depth)[0];
        int col = cells.get(depth)[1];

        DFS(depth + 1, gCnt, rCnt);

        // G 는 Grid 에서 3 으로 칭한다.
        if(gCnt < G) {
            grid[row][col] = 3;
            DFS(depth + 1, gCnt + 1, rCnt);
            grid[row][col] = 2;
        }

        // R 은 Grid 에서 4로 칭한다.
        if(rCnt < R) {
            grid[row][col] = 4;
            DFS(depth + 1, gCnt, rCnt + 1);
            grid[row][col] = 2;
        }
    }

    static int BFS() {
        int[][] state = new int[N][M];
        int[][] time = new int[N][M];
        ArrayDeque<int[]> queue = new ArrayDeque<>();

        for(int i = 0; i < N; i++) {
            for(int j = 0; j < M; j++) {
                state[i][j] = grid[i][j];
                if(grid[i][j] == 3 || grid[i][j] == 4) {
                    queue.add(new int[] {i, j, grid[i][j], 0});
                }
            }
        }

        int cnt = 0;

        while(!queue.isEmpty()) {
            int[] cur = queue.poll();

            int cr = cur[0];
            int cc = cur[1];
            int color = cur[2];
            int t = cur[3] + 1;

            if(state[cr][cc] == 5) continue;

            for(int dir = 0; dir < 4; dir++) {
                int nr = cr + dr[dir];
                int nc = cc + dc[dir];

                if(nr < 0 || nr >= N || nc < 0 || nc >= M) continue;

                if(state[nr][nc] == 1 || state[nr][nc] == 2) {
                    state[nr][nc] = color;
                    time[nr][nc] = t;

                    queue.add(new int[] {nr, nc, color, t});
                } else if(state[nr][nc] == 3 || state[nr][nc] ==4) {
                    if(state[nr][nc] != color && time[nr][nc] == t) {
                        state[nr][nc] = 5;
                        cnt++;
                    }
                }
            }
        }

        return cnt;
    }
}
