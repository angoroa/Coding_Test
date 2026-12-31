import java.util.*;

class Solution {
    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;

        // 상,하,좌,우
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};


        // dist 배열 선언
        int[][] dist = new int[rows][cols];

        // dist 배열 초기화
        for(int[] row:dist){
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[0][0] = 0; //출발 칸까지 가는데 든 노력

        // PQ 선언
        // 기존: {확률, 노드}
        // 이번: {노력, 행, 열}
        PriorityQueue<int[]>pq = new PriorityQueue<>((a,b)-> a[0] - b[0]);
        pq.offer(new int[]{0,0,0});

        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int r = cur[1];
            int c = cur[2];
            int effort = cur[0];

            for (int i=0; i<4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];
                if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) continue;

                int diff = Math.abs(heights[r][c] - heights[nr][nc]);
                int ne = Math.max(effort, diff);

                if(dist[nr][nc] > ne){
                    dist[nr][nc] = ne;
                    pq.offer(new int[]{ne,nr,nc});
                } 
            }
        }
        return dist[rows-1][cols-1];



        
    }
}