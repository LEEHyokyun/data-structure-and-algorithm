package week43;

public class FloyidWahsall_ASIS {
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
        int count = 0;
        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < n ; j++){
                if(i != j && graph[i][j]) count++;
            }

            if(count == n - 1) answer++;
        }

        return answer;
    }
}
