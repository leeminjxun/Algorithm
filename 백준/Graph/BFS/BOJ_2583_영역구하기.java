package 백준.Graph.BFS;

import java.io.*;
import java.util.*;

public class BOJ_2583_영역구하기 {
    static int[] dr = {-1, 1, 0, 0};
    static int[] dc = {0, 0, -1, 1};

    static int M, N, K;
    static boolean[][] grid;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        grid = new boolean[N][M];

        for(int i = 0; i < K; i++) {
            st = new StringTokenizer(br.readLine());

            int r1 = Integer.parseInt(st.nextToken());
            int c1 = Integer.parseInt(st.nextToken());
            int r2 = Integer.parseInt(st.nextToken());
            int c2 = Integer.parseInt(st.nextToken());

            for(int r = r1; r < r2; r++) {
                for(int c = c1; c < c2; c++) {
                    grid[r][c] = true;
                }
            }
        }

        int cnt = 0;
        List<Integer> sizeList = new ArrayList<>();

        for(int i = 0; i < N; i++) {
            for(int j = 0; j < M; j++) {
                if(!grid[i][j]) {
                    cnt++;
                    sizeList.add(BFS(i, j));
                }
            }
        }

        Collections.sort(sizeList);

        System.out.println(cnt);
        for(int size : sizeList) {
            System.out.print(size + " ");
        }
    }

    static int BFS(int r, int c) {
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[] {r, c});

        grid[r][c] = true;

        int size = 0;

        while(!q.isEmpty()) {
            int[] cur = q.poll();

            int cr = cur[0];
            int cc = cur[1];

            size++;

            for(int dir = 0; dir < 4; dir++) {
                int nr = cr + dr[dir];
                int nc = cc + dc[dir];

                if(nr < 0 || nr >= N || nc < 0 || nc >= M) continue;
                if(grid[nr][nc]) continue;

                grid[nr][nc] = true;
                q.add(new int[] {nr, nc});
            }
        }

        return size;
    }
}
