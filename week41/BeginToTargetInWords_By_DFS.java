package week41;

public class BeginToTargetInWords_By_DFS {
    static int answer = Integer.MAX_VALUE;
    static boolean[] isSelected;

    public int solution(String begin, String target, String[] words) {

        /*
         * begin > target 으로 변환하는 가장 짧은 변환 과정
         * words에 있는 단어를 가장 최악의 경로로 접근할때의 시간 복잡도 추론하기
         */

        if(isNotInWords(target, words)) return 0;

        isSelected = new boolean[words.length];

        answer = dfs(begin, target, words, 0);

        return (answer == Integer.MAX_VALUE) ? 0 : answer;
    }

    static int dfs(String begin, String target, String[] words, int count){

        if(target.equals(begin)){
            //System.out.println("현재 단어가 target입니다. : " + target);
            //System.out.println("현재 count : " + count);
            return Math.min(answer, count);
        }

        for(int i = 0 ; i < words.length ; i++){

            String cur = words[i];
            //System.out.println("현재 단어 : " + cur);

            if(isSelected[i]) continue;

            if(isPossible(begin, cur)) {
                isSelected[i] = true;
                answer = dfs(cur, target, words, count + 1);
            }

            isSelected[i] = false;
        }

        return answer;
    }

    static boolean isPossible(String begin, String cur){

        int count = 0;

        for(int i = 0 ; i < begin.length() ; i++){
            char c1 = begin.charAt(i);
            char c2 = cur.charAt(i);

            if(c1 != c2) count++;

            if(count > 1) return false;
        }

        return true;

    }

    static boolean isNotInWords(String target, String[] words){

        //words안에 target 단어가 없으면 true 반환.

        for(String word : words) if(word.equals(target)) return false;

        return true;
    }
}
