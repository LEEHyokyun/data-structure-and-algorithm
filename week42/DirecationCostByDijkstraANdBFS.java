package week42;

import java.util.Arrays;
import java.util.PriorityQueue;

public class DirecationCostByDijkstraANdBFS {
    static class Node{
        int x;
        int y;
        int dir;
        int fare;

        public Node(int x, int y, int dir, int fare){
            this.x = x;
            this.y = y;
            this.dir = dir;
            this.fare = fare;
        }
    }

    static int[] dx = {-1,1,0,0};
    static int[] dy = {0,0,-1,1};

    static int INF = Integer.MAX_VALUE;

    public int solution(int[][] board) {
        return dijkstra(board, board.length);
    }

    static int dijkstra(int[][] board, int N){

        int[][][] cost = new int[N][N][2];

        for(int i = 0 ; i < N ; i++){
            for(int j = 0 ; j < N ; j++){
                Arrays.fill(cost[i][j], INF);    // 000 -> INFINFIF
            }
        }

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.fare - b.fare);

        cost[0][0][0] = 0;
        cost[0][0][1] = 0;

        pq.offer(new Node(0,0,0,0));
        pq.offer(new Node(0,0,1,0));

        while(!pq.isEmpty()){
            Node cur = pq.poll();

            if(cur.fare > cost[cur.x][cur.y][cur.dir]) continue;

            for(int i = 0 ; i < 4 ; i++){
                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];

                if(nx < 0 || ny < 0 || nx >= N || ny >= N) continue;
                if(board[nx][ny] == 1) continue;

                int nextDir = -1;
                if(nx == cur.x) nextDir = 0;//-
                else nextDir = 1;    //|

                int nextFare = cur.fare + 100;
                if(cur.dir != nextDir) nextFare += 500;

                if(nextFare < cost[nx][ny][nextDir]){
                    cost[nx][ny][nextDir] = nextFare;
                    pq.offer(new Node(nx, ny, nextDir, nextFare)); //반영 거리 = 무조건 갱신된 거리
                }
            }

        }

        return Math.min(cost[N-1][N-1][0], cost[N-1][N-1][1]);
    }
}
