package week41;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class StudyCoursesBySimulationAndStackASIS {
    static class Plan{

        String course;
        int start;
        int end;

        public Plan(String course, int start, int end){
            this.course = course;
            this.start = start;
            this.end = end;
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
                            to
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

            Plan cur = stack.peek();

            if(cur.end > list.get(i).start){
                stack.push(list.get(i));
            }else{
                answer.add(stack.pop().course);
                stack.push(list.get(i));
            }

        }

        if(!stack.isEmpty()) answer.add(stack.pop().course);

        return answer.toArray(new String[0]);
    }
}
