package week44;

import java.util.*;

public class Islands_By_BFS {

    static List<Integer> list = new ArrayList<>();

    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1,};
    static int[][] graph;
    static boolean[][] visited;

    public int[] solution(String[] maps) {

        /*
         * - X = 바다
         * - 숫자  = 무인도, 각 무인도에서 얼마나 머물 수 있는가
         */
        int n = maps[0].length();
        int m = maps.length;

        graph = new int[m][n];
        visited = new boolean[m][n];

        for(int i = 0 ; i < m ; i++){

            char[] chars = maps[i].toCharArray();

            for(int j = 0 ; j < n ; j++){

                char ch = chars[j];

                graph[i][j] = (Character.isDigit(ch)) ? ch - '0' : 0;

            }
        }


        for(int i = 0 ; i < m ; i++){
            for(int j = 0 ; j < n ; j++){
                if(visited[i][j]) continue;
                if(graph[i][j] == 0) continue;

                list.add(bfs(new int[]{i, j}, n, m));
            }
        }

        if(list == null || list.size() == 0) return new int[]{-1};
        else {
            Collections.sort(list);

            int[] answer = new int[list.size()];
            for(int i = 0 ; i < list.size() ; i++) answer[i] = list.get(i);

            return answer;
        }
    }

    static int bfs(int[] start, int n, int m){

        Queue<int[]> q = new ArrayDeque<>();
        q.offer(start);
        visited[start[0]][start[1]] = true;

        int num = 0; //graph[start[0]][start[1]];

        while(!q.isEmpty()){

            int[] cur = q.poll();
            int cx = cur[0];
            int cy = cur[1];

            num += graph[cx][cy];

            for(int i = 0 ; i < 4 ; i++){
                int nx = cx + dx[i];
                int ny = cy + dy[i];

                if(nx < 0 || ny < 0 || nx >= m || ny >= n) continue;
                if(visited[nx][ny]) continue;
                if(graph[nx][ny] == 0) continue;

                q.offer(new int[]{nx, ny});
                visited[nx][ny] = true;
            }
        }

        return num;
    }
}
