import java.util.*;
class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        // 빈 목록 생성 
        List<List<double[]>>graph = new ArrayList<>();
        for(int i=0; i<n; i++){
            graph.add(new ArrayList<>());
        }

        // dist 배열 생성
        double[] dist = new double[n]; // 애초에 java에서 new double[n]은 처음부터 0으로 채워져 있다.
        dist[start_node] = 1;

        // 간선 채우기
        for(int i=0; i< edges.length; i++){
            int from = edges[i][0];
            int to = edges[i][1];
            double p = succProb[i];
            
            graph.get(from).add(new double[]{to,p});
            graph.get(to).add(new double[]{from,p});
        }

        // PQ
        PriorityQueue<double[]>pq = new PriorityQueue<>((a,b) -> Double.compare(b[0], a[0]));
        pq.offer(new double[]{1, start_node});

        // 다익스트라: 확률이 가장 높은 노드부터 꺼내 이웃의 확률 갱신
        // (쉽게 파악하는 법): 꺼내는 순간 답이 확정되니까 더 돌아가도 값이 절대 좋아지지 않음 !!
        // 문제에서 원하는 가장 좋은 값부터 꺼낸다
        while(!pq.isEmpty()){
            double[] cur = pq.poll();
            int node = (int)cur[1];
            double prob = cur[0];

            for(double[] e : graph.get(node)){
                int next = (int)e[0];
                double np = prob * e[1];

                if (dist[next] < np){
                    dist[next] = np;
                    pq.offer(new double[]{np, next});
                }
            }
        }
        return dist[end_node];
    }
}