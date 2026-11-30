package week40;

import java.util.Arrays;
import java.util.PriorityQueue;

public class RacingCarByDijkstra {
    static class Car{
        int x;
        int y;
        int dir;
        int fare;

        public Car(int x, int y, int dir, int fare){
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
        /*
         * N * N
         * 직선 -> 100원, 코너 -> 500원
         * 방향에 따른 가중치를 관리해야하기에 BFS보다는 다익스트라.
         * 상태관리 + 비용관리
         */

        int size = board.length;

        return dijkstra(board, size);

    }

    static int dijkstra(int[][] board, int size){

        //가중치 지도
        int[][][] cost = new int[size][size][2];

        for(int i = 0 ; i < size ; i++){
            for(int j = 0 ; j < size ; j++){
                Arrays.fill(cost[i][j], INF);
            }
        }

        PriorityQueue<Car> pq = new PriorityQueue<>((a, b) -> a.fare - b.fare);

        //방향은 두가지가 있을 수 있고, 출발점은 0,0
        cost[0][0][0] = 0;
        cost[0][0][1] = 0;

        pq.offer(new Car(0,0,0,0)); //x y dir fare
        pq.offer(new Car(0,0,1,0));

        while(!pq.isEmpty()){

            Car cur = pq.poll();

            //현재 도착한 곳에서 자세/상태의 비용이 현재 알려진 비용보다 크다면 볼 필요 없음
            if(cur.fare > cost[cur.x][cur.y][cur.dir]) continue;

            for(int i = 0 ; i < 4 ; i++){

                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];

                if(nx < 0 || ny < 0 || nx >= size || ny >= size) continue;
                if(board[nx][ny] == 1) continue;

                //방향 규정
                int nextDir = -1;
                if(nx == cur.x) nextDir = 0; //누워있는 방향
                else if(ny == cur.y) nextDir = 1; //세운 방향

                int nextFare = cur.fare + 100;
                if(cur.dir != nextDir) nextFare += 500;

                if(nextFare < cost[nx][ny][nextDir]){
                    cost[nx][ny][nextDir] = nextFare;
                    /*
                     * 일반적인 다익스트라(가중치 정해져있는 경우) -> 해당 가중치
                     * 지금은 상태/방향에 따라 달라지므로 그때 그때 반영
                     */
                    pq.offer(new Car(nx, ny, nextDir, nextFare));
                }

            }

        }


        return Math.min(
                cost[size - 1][size - 1][0],
                cost[size - 1][size - 1][1]
        );
    }
}
