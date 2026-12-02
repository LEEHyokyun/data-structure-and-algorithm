package week40;

import java.util.*;

public class CoursesAndMenu_By_DFS_And_Sort {
    static List<String> list = new ArrayList<>();
    static Map<String, Integer> map = new HashMap<>();

    public String[] solution(String[] orders, int[] course) {

        /*
         * course 수에 해당하는 단품 메뉴들을 조합해서 가장 많이 나온(동등 까지) 조합을
         * 오름차순 순으로 반환
         */
        for(int c : course){
            for(String order : orders){
                dfs(getArranged(order), c, 0, 0, "");
            }
        }

        List<String> answer = getCourseList(course, map);
        String[] result = new String[answer.size()];

        int idx = 0;
        for(String ans : answer){
            result[idx++] = ans;
        }

        Arrays.sort(result);

        return result;

        //return "answer";
    }

    static List<String> getCourseList(int[] course, Map<String, Integer> map){

        List<String> answer = new ArrayList<>();

        for(int standard : course){

            int max = 0;

            //전 결과에 대해 순회를 해야 최대 개수를 알 수 있음
            for(String key : map.keySet()){

                if(key.length() == standard){
                    max = Math.max(max, map.get(key));
                }

            }

            //2회이상 주문이 되었어야 함
            if(max < 2) continue;

            for(String key : map.keySet()){
                if(max == map.get(key) && key.length() == standard) answer.add(key);
            }

        }

        return answer;

    }

    static void dfs(String order, int c, int count, int idx, String menu){

        if(count == c){

            int val = map.getOrDefault(menu, 0);
            map.put(menu, val + 1);

            return;
        }

        for(int i = idx ; i < order.length() ; i++){

            dfs(order, c, count + 1, i + 1, menu + order.charAt(i));

        }

    }

    static String getArranged(String order){

        char[] ch = order.toCharArray();

        Arrays.sort(ch);

        return new String(ch);

    }
}
