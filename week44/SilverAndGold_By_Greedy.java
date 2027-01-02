package week44;

public class SilverAndGold_By_Greedy {
    public long solution(int a, int b, int[] g, int[] s, int[] w, int[] t) {

        /*
         * 전달되어야 하는 금 - a kg
         * 전달되어야 하는 은 - b kg
         * i번 도시에는 금 g[i], 은 s[i]이 있음
         * 편도로 이동하는데 t[i] 시간 걸리고, 최대 w[i] 광물 운반 가능
         */

        /*
         * 금 akg, 은 bkg을 전달할 수 있는 가장 빠른 시간
         * 소요 시간 -> 가능하면 소요 시간 줄이고 불가능하면 소요 시간 늘린다.
         */

        long left = 0;
        long right = 0;
        long maxTime = 0;
        for(int time : t) maxTime = Math.max(time, maxTime);

        right = 2 * maxTime * a + 2 * maxTime * b;

        while(left <= right){

            long mid = (left + right) / 2;

            //mid : 걸리는 시간
            if(isPossible(mid, a, b, g, s, w, t)) right = mid - 1;
            else left = mid + 1;

        }

        //최소값
        return left;
    }

    //mid : 걸리는 소요 시간
    static boolean isPossible(long mid, int a, int b, int[] g, int[] s, int[] w, int[] t){

        long gold = 0;
        long silver = 0;
        long weight = 0;

        for(int i = 0 ; i < g.length ; i++){

            //가능한 왕복 횟수
            long count = mid / (2 * t[i]);

            //나머지가 걸리는 시간보다 남으면 1번 더 갈 수 있음(편도)
            if((mid % (2 * t[i])) >= t[i]) count++;

            long capacity = count * w[i];

            //운반 가능한 총 금의 양, capacity
            gold += Math.min(g[i], capacity);
            silver += Math.min(s[i], capacity);
            weight += Math.min((long) g[i] + s[i], capacity);
        }

        return gold >= a && silver >= b && weight >= (long) a + b;
    }
}
