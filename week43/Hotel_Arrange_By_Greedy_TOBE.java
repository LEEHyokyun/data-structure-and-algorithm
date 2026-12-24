package week43;

import java.util.Arrays;
import java.util.PriorityQueue;

public class Hotel_Arrange_By_Greedy_TOBE {
    public int solution(String[][] book_time) {
        //결론적으로 동시 비교가 가능해야 한다, 단순 정렬만으로는 파악 불가
        //단순히 greedy가 아니라, 이전의 비교 항목이 살아있으려면 pq/queue 고려
        Arrays.sort(book_time, (a, b) -> a[0].compareTo(b[0]));

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int count = 0;

        for(String[] time : book_time){

            String[] start = time[0].split(":");
            String[] end = time[1].split(":");

            int startTime = Integer.parseInt(start[0]) * 60 + Integer.parseInt(start[1]);
            int endTime = Integer.parseInt(end[0]) * 60 + Integer.parseInt(end[1]);

            //동시비교
            if(!pq.isEmpty() && pq.peek() <= startTime){
                //pq = 필요한 객실 예약 수
                System.out.println("startTime 조건 만족");
                pq.poll();
            }

            //카운트 기준
            pq.offer(endTime + 10);
            //count++;
        }

        return pq.size();
    }
}
