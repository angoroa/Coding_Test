class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        // 빈 목록 준비
        List<List<int[]>> graph = new ArrayList<>();
        for (int i=0; i<=n; i++){
            graph.add(new ArrayList<>());
        }

        // 빈 배열 준비
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // 간선 채우기
        for(int[] t: times){
            int from = t[0];
            int to = t[1];
            int cost = t[2];

            graph.get(from).add(new int[]{to, cost});
        }
        PriorityQueue<int[]>pq = new PriorityQueue<>((a,b) -> a[0] - b[0]);

        // k번부터 k번까지의 거리
        pq.offer(new int[]{0,k});

        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int node = cur[1];
            int d = cur[0];

            for(int[] e: graph.get(node)){
                int next = e[0]; 
                int nd = d + e[1];

                if(dist[next] > nd){
                    dist[next] = nd;
                    pq.offer(new int[]{nd, next});
                }
            }
        }
        int max = dist[1];
        for(int i=1; i<=n; i++){
            if (dist[i] == Integer.MAX_VALUE) return -1;
            max = Math.max(max, dist[i]);
        }
        return max;





        


    }
}