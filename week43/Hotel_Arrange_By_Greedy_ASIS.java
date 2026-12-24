package week43;

import java.util.Arrays;

public class Hotel_Arrange_By_Greedy_ASIS {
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

            if(s1 == s2) return s3 - s4;

            return s1 - s2;
        });

        int count = 0;
        int prev = 0;

        for(String[] time : book_time){

            String[] start = time[0].split(":");
            String[] end = time[1].split(":");

            int startTime = Integer.parseInt(start[0]) * 60 + Integer.parseInt(start[1]);
            int endTime = Integer.parseInt(end[0]) * 60 + Integer.parseInt(end[1]);

            if(prev == 0) {
                prev = endTime;
                count++;

                continue;
            }

            //시작시간이 겹치면 객실수 + 1, 아니면 이전 객실 그대로 사용
            if(startTime < prev + 10) count++;
            else continue;

        }

        return count;
    }
}
