package week44;

public class Delivery_By_Greedy_문제조건을_모두_모델링하려하지말고_필요한부분으로_결과를도출하는_생각 {
    public long solution(int cap, int n, int[] deliveries, int[] pickups) {

        /*
         * 모든 배달/수거를 마치고 물류 창고까지 돌아올 수 있는 최소 이동 거리
         * - 트럭에 최대 cap개, 배달 상자 싣고 배달 + 수거하고 물류창고에 내림(왕복)
         */

        /*
         * 멀리있는 집부터 최대한 많이 배달
         * cap * 2를 할 필요없이, 배달 cap + 수거 cap 별도 관리
         */

        long answer = 0;
        long delivery = 0;
        long pickup = 0;

        //먼곳에서부터 배달/수거량 누적
        for(int i = n - 1 ; i >= 0 ; i--){

            //먼곳에서 수거/배달한 물량이 있다면 순차적으로 배달/수거 진행
            delivery += deliveries[i];
            pickup += pickups[i];

            /*
             * "수거해야 하는 양 / 배달해야 하는 양 각각 0보다 크면 거기까지 가야 한다."
             * "증감 후 결과가 0보다 작으면 배달/수거를 안가도 된다는 것."
             * 가장 먼 거리까지 cap을 기준으로 일단 왕복해나간다, -가 된다면 그만큼 여유가 생긴다는 의미.
             */
            while(delivery > 0 || pickup > 0){

                delivery -= cap;
                pickup -= cap;

                answer += (long) (i + 1) * 2;
            }

        }

        return answer;

    }
}
