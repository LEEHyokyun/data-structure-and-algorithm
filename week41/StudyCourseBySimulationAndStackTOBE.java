package week41;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class StudyCourseBySimulationAndStackTOBE {
    static class Plan{

        String course;
        int start;
        int duration;

        public Plan(String course, int start, int duration){
            this.course = course;
            this.start = start;
            this.duration = duration;
        }

    }

    public String[] solution(String[][] plans) {

        /*
         * 새로운 과제 시작 시 기존 진행 중 과제 멈춤
         * 진행 중 과제 끝냈을때 멈춘 과제를 이어서 진행(신규 과제가 있으면 신규 과제부터 진행)
         */
        List<Plan> list = new ArrayList<>();

        for(String[] plan : plans){

            String course = plan[0];
            String[] start = plan[1].split(":");
            String time = plan[2];

            int from = Integer.parseInt(start[0]) * 60 + Integer.parseInt(start[1]);
            int to = from + Integer.parseInt(time);

            list.add(new Plan(
                            course,
                            from,
                            Integer.parseInt(time)
                    )
            );

        }

        Collections.sort(list, (a, b) -> a.start - b.start);

        List<String> answer = new ArrayList<>();

        Stack<Plan> stack = new Stack<>();
        stack.push(
                list.get(0)
        );

        /*
         * 과제의 남은 시간을 구분해야 한다.
         */
        for(int i = 1 ; i < list.size() ; i++){

            Plan next = list.get(i);

            //시작 시간을 기준으로 과제 진행 시간을 계산한다.
            int available = next.start - list.get(i-1).start;

            while(available > 0 && !stack.isEmpty()){
                Plan cur = stack.pop();

                if(cur.duration <= available){
                    answer.add(cur.course);
                    available -= cur.duration;
                }else {
                    cur.duration -= available; //시작 시간 차이만큼은 일단 이전 과제를 진행한 상태임
                    stack.push(cur);
                    available = 0; //현재 확보한 시간을 모두 과제에 사용한 상태이기에 0
                }
            }

            stack.push(next);
        }

        while(!stack.isEmpty()) answer.add(stack.pop().course);

        return answer.toArray(new String[0]);
    }
}
