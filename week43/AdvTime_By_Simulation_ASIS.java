package week43;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class AdvTime_By_Simulation_ASIS {

    class Solution {

        static class Log{
            long start;
            long end;

            public Log(long start, long end){
                this.start = start;
                this.end = end;
            }
        }

        public String solution(String play_time, String adv_time, String[] logs) {

            /*
             * 시청자들이 많이 보는 구간에 공익 광고
             * - 공익광고를 어디에 삽입할 것인가
             * - 가장 많이 보는 시간이 아니라, 누적 시간이 가장 많이 나오는 곳임(겹치는게 아니라 누적)
             * - 공익광고가 들어갈 시작 시각을 String 형태로 HH:MM:SS
             */

            /*
             * 시작시간을 기준으로 우선순위 큐, 겹치면 count+
             * 안겹치면 큐에서 삭제
             */

            String[] play = play_time.split(":");
            String[] adv = adv_time.split(":");

            long advTime = Integer.parseInt(adv[0]) * 3600 + Integer.parseInt(adv[1]) * 60 + Integer.parseInt(adv[2]);
            long playTime = Integer.parseInt(play[0]) * 3600 + Integer.parseInt(play[1]) * 60 + Integer.parseInt(play[2]);

            if(advTime == playTime) return "00:00:00";

            List<Log> list = new ArrayList<>();

            for(String log : logs){

                String[] condition = log.split("-");
                String[] startTime = condition[0].split(":");
                String[] endTime = condition[1].split(":");

                long start = Integer.parseInt(startTime[0]) * 3600 + Integer.parseInt(startTime[1]) * 60 + Integer.parseInt(startTime[2]);
                long end = Integer.parseInt(startTime[0]) * 3600 + Integer.parseInt(startTime[1]) * 60 + Integer.parseInt(startTime[2]);

                list.add(new Log(
                        start,
                        end
                ));
            }

//            Collections.sort(list, (a, b) -> {
//                if(a.start == b.start) return a.end - b.end;
//                return a.start - b.start;
//            });

            PriorityQueue<Log> pq = new PriorityQueue<>();
            String answer = "";

            for(Log log : list){

                if(!pq.isEmpty() && log.start < pq.peek().end){
                    //answer = Math.min(pq.peek().start, answer);
                    continue;
                }

                if(!pq.isEmpty() && log.start >= pq.peek().end){
                    pq.poll();
                }

                pq.offer(log);
            }

            return answer;
        }
    }
}
