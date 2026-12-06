package week41;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class OrangePickAndSortByGreedy {
    static Map<Integer, Integer> map = new HashMap<>();
    static Integer[] counts;

    public int solution(int k, int[] tangerine) {

        /*
         * 수확한 귤 중 k개를 골라 상자 하나에 담아 판매
         * - 크기별 분류 시 서로 다른 종류의 수를 최소화
         * - 귤의 개수를 k개로 맞추되 크기 분류 가지 수가 최소가 되도록
         */

        /*
         * targerine 숫자순 정렬 후 map에 반영하면서 k개 카운팅
         */

        Arrays.sort(tangerine);

        for(int size : tangerine){
            int count = map.getOrDefault(size, 0);
            map.put(size, count + 1);
        }

        counts = new Integer[map.size()];
        int i = 0;

        for(int value : map.values()){
            counts[i++] = value;
        }

        //원시형 배열은 Collections.reverseOrder()
        Arrays.sort(counts, (a,b) -> b - a);

        int answer = 0;
        int current = 0;

        for(int count : counts){
            current += count;
            answer++;

            if(current >= k) break;
        }

        return answer;

    }
}
