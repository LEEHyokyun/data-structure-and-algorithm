package week40;

import java.util.Arrays;

public class AllNodesWithMinWeightByKruskal {
    static int[] parent;

    public int solution(int n, int[][] costs) {

        parent = new int[n];
        for(int i = 0 ; i < parent.length ; i++) parent[i] = i;

        int answer = 0;

        Arrays.sort(costs, (a, b) -> a[2] - b[2]);

        for(int[] cost : costs){

            int from = cost[0];
            int to = cost[1];
            int weight = cost[2];

            if(getParent(from) != getParent(to)){
                union(from, to); //두 행선지의 그룹을 같게 만든다.
                answer += weight;
            }

        }

        return answer;
    }

    static int getParent(int node){

        if(parent[node] == node) return node;

        return parent[node] = getParent(parent[node]);

    }

    static void union(int node1, int node2){

        int parentFrom = parent[node1];
        int parentTo = parent[node2];

        if(parentFrom != parentTo) parent[parentTo] = parentFrom;

    }
}
