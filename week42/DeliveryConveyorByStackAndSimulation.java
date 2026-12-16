package week42;

import java.util.Stack;

public class DeliveryConveyorByStackAndSimulation {
    public int solution(int[] order) {

        /*
         * 1 ~ n 오름차순으로 컨테이너 벨트에 일렬로 놓여 전달된다.
         * 현재 트럭에 실어야 할 숫자가 아니라면 다른 곳에 보관(Stack)
         * 보조를 이용해도 불가능하면 상자 싣지 않는다.
         */

        Stack<Integer> stack = new Stack<>();
        int length = order.length;


        int idx = 1;
        int answer = 0;

        for(int i = 0 ; i < length ; i++){

            int target = order[i];

            /*
             * 메인 컨테이너에서 뽑기
             * - 기본적으로 idx가 length 이하의 숫자여야 한다.
             * - stack이 비어있으면 일단 넣고, 가장 위의 숫자가 target보다 작아야 한다.
             */
            while(idx <= length && (stack.isEmpty() || stack.peek() < target)){
                stack.push(idx++);
            }

            //stack.peek()이 원하는 상자임(위 조건에 따라)
            if(stack.peek() == target && !stack.isEmpty()){
                stack.pop();
                answer++;
                //이게 안되면 안되는 것
            }else break;

        }

        return answer;
    }
}
