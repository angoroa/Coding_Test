import java.util.*;

class Solution {
    public int solution(int N, int[][] road, int K) {
        // int[][] road = [[1,2,1], [2,3,3], [1,3,2]];
        
        // 빈 목록 준비
        List<List<int[]>>graph = new ArrayList<>();
        for(int i=0; i <= N; i++){
            graph.add(new ArrayList<>());
        }
        
        // 간선 정보 채우기
        for(int[] r: road){
            int from = r[0], to = r[1], cost = r[2];
            graph.get(from).add(new int[]{to, cost});
            graph.get(to).add(new int[]{from, cost});
        }
        // 배열 초기화
        int[] dist = new int[N+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[1] = 0;
        
        
        // PQ로 탐색
        // 항상 가장 가까운 마을부터 처리
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[0] - b[0]);
        pq.offer(new int[]{0,1});
        
        
        // pq = {1~n까지의 거리, n번 노드}
        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int d = cur[0];
            int node = cur[1];
            
            for(int[] e: graph.get(node)){
                int next = e[0];
                int nd = d + e[1];
                
                if(dist[next] > nd) {
                    dist[next] = nd;
                    pq.offer(new int[]{nd,next});
                }
            }
        }
int answer = 0;                             
for (int i = 1; i <= N; i++) {
    if (dist[i] <= K) answer++;
}
return answer;
        
        


    }
}