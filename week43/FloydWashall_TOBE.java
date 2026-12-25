package week43;

public class FloydWashall_TOBE {
    public int solution(int n, int[][] results) {

        /*
         * 전이관계 확장 = 플로이드워셜
         */
        boolean[][] graph = new boolean[n+1][n+1];

        for(int[] result : results){
            int win = result[0];
            int lose = result[1];

            graph[win][lose] = true;
        }

        for(int k = 1 ; k <= n ; k++){
            for(int i = 1 ; i <= n ; i++){
                for(int j = 1 ; j <= n ; j++){
                    if(graph[i][k] && graph[k][j]) graph[i][j] = true;
                }
            }
        }

        int answer = 0;
        for(int i = 1 ; i <= n ; i++){
            int count = 0;

            for(int j = 1 ; j <= n ; j++){
                //순위 - 내가 상대를 이기거나, 상대가 나를 이기거나
                if(i != j && (graph[i][j] || graph[j][i])) count++;
            }

            if(count == n - 1) answer++;
        }

        return answer;
    }
}
