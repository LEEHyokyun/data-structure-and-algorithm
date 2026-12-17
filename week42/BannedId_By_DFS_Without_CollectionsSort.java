package week42;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class BannedId_By_DFS_Without_CollectionsSort {
    static Set<String> result = new HashSet<>();
    static boolean[] selected;

    public int solution(String[] user_id, String[] banned_id) {

        /*
         * 응모자 아이디 목록
         * 불량 사용자 목록
         * 제재 아이디(*아이디중 1곳이 *표시)
         * - 단, 제재 아이디에 같은 응모아이디가 들어갈 수는 없다.
         */
        selected = new boolean[user_id.length];

        dfs(user_id, banned_id, 0);

        return result.size();
    }

    static void dfs(String[] user_id, String[] banned_id, int idx){

        if(idx == banned_id.length){

            List<String> list = new ArrayList<>();

            for(int i = 0 ; i < user_id.length ; i++){
                //선택된 응모자들에 대해 결과 구성 : visited를 활용한다.
                if(selected[i]) list.add(user_id[i]);
            }

            //조합이기에 모든 경우의 수 가능, 중복되는 경우의 수 제거
            //이론상으로는 그런데, selected 기준으로 정렬, selected는 순서보장하므로 없어도 가능하긴 함
            //Collections.sort(list);

            result.add(String.join(",", list));

            return;
        }

        /*
         * 선택 -> 결과의 누적.
         */

        for(int i = 0 ; i < user_id.length ; i++){

            if(selected[i]) continue;
            if(user_id[i].length() != banned_id[idx].length()) continue;
            if(!isMatched(user_id[i], banned_id[idx])) continue;

            selected[i] = true;
            dfs(user_id, banned_id, idx + 1);
            selected[i] = false;
        }

    }

    static boolean isMatched(String cur, String target){

        for(int i = 0 ; i < target.length() ; i++){

            char c1 = cur.charAt(i);
            char c2 = target.charAt(i);

            if(c2 == '*') continue;
            if(c1 != c2) return false;
        }

        return true;
    }
}
