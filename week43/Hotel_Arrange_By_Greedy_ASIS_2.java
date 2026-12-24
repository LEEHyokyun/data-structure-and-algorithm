package week43;

import java.util.Arrays;

public class Hotel_Arrange_By_Greedy_ASIS_2 {
    public int solution(String[][] book_time) {

        /*
         * 한 번 사용한 객실은 퇴실 시간을 기준으로 10분 청소 후 사용 가능
         */
        Arrays.sort(book_time, (a, b) -> {

            String[] standard1 = a[1].split(":");
            String[] standard2 = b[1].split(":");

            String[] standard3 = a[0].split(":");
            String[] standard4 = b[0].split(":");

            int s1 = Integer.parseInt(standard1[0]) * 60 + Integer.parseInt(standard1[1]);
            int s2 = Integer.parseInt(standard2[0]) * 60 + Integer.parseInt(standard2[1]);

            int s3 = Integer.parseInt(standard3[0]) * 60 + Integer.parseInt(standard3[1]);
            int s4 = Integer.parseInt(standard4[0]) * 60 + Integer.parseInt(standard4[1]);

            if(s3 == s4) return s1 - s2; //도착 시간

            return s3 - s4; //시작 시간
        });

        int count = 0;
        //int prev = 0;
        int prevStart = 0;
        int prevEnd = 0;
        int prevInterval = 0;

        /*
         * 가장 작은 항목이 나타나면 그것으로 교체하고, 그것을 기준으로 다른 것들이 유지 가능한지 확인
         */

        for(String[] time : book_time){

            String[] start = time[0].split(":");
            String[] end = time[1].split(":");

            int startTime = Integer.parseInt(start[0]) * 60 + Integer.parseInt(start[1]);
            int endTime = Integer.parseInt(end[0]) * 60 + Integer.parseInt(end[1]);
            int interval = endTime - startTime;

            System.out.println("현재 시작 시간 : " + startTime);
            System.out.println("현재 도착 시간 : " + endTime);

            if(prevStart == 0) {
                prevStart = startTime;
                prevEnd = endTime;
                prevInterval = endTime - startTime;

                count++;

                System.out.println("최초 시작 카운트 : " + 1);

                continue;
            }

            if(startTime < prevEnd + 10){
                count++;
            }else {
                continue;
            }

            if(interval < prevInterval){
                prevStart = Math.min(startTime, prevStart);
                prevEnd = Math.min(endTime, prevEnd);
            }


            //시작시간이 겹치면 객실수 + 1, 아니면 이전 객실 그대로 사용
//             if(startTime < prev + 10) {
//                 System.out.println("지금 시작 시간이 이전 끝나는 시간 + 10 미만, 카운트 증가");
//                 count++;
//             }else {
//                 System.out.println("지금 시작 시간이 이전 끝나는 시간 + 10 초과, 이용 가능(카운트 그대로)");
//                 continue;
//             }

        }

        return count;
    }
}
