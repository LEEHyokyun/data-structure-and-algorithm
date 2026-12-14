package week42;

import java.util.Arrays;

public class HighWayCameraByGreedy {
    public int solution(int[][] routes) {

        Arrays.sort(routes, (a, b) -> {
            if(a[1] == b[1]) return a[0] - b[0];
            return a[1] - b[1];
        });

        int count = 1;
        int prev = routes[0][1];

        /*
         * 종료시간이 빠른 시간 기준 다음 출발 시간이 종료시간 이내(이하)라면 OK
         */
        for(int i = 1 ; i < routes.length ; i++){

            int start = routes[i][0];
            int end = routes[i][1];

            if(start <= prev) {
                continue;
            }else {
                count++;
                prev = end;
            }

        }

        return count;

    }
}
