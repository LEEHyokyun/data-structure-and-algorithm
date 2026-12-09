package week41;

public class 양궁대회_DFS_And_BackTracking {
    static int maxDiff;
    static int[] answer;

    public int[] solution(int n, int[] info) {

        /*
         * 라이언(나) vs 상대(어피치)
         * - 상대가 화살 n발 다 쏜 후에 내가 n발 쏜다.
         * - 상대가 k(1~10)점을 a발, 내가 b발 맞혔을 경우 더 많은 화살을 맞춘 선수가 k점.
         * (동일하게 맞췄다면 상대가 그 점수를 가져간다.)
         * - 최종 점수가 같을 경우 상대가 우승자.
         */

        /*
         * n발을 쏴야할때, 쏴야하는 점수 -> 상대를 가장 큰 점수 차로 "이기기 위한".
         */

        //info - > 10 9 8 7 6 ... 에 대한 점수

        int[] lion = new int[11];

        dfs(info, lion, n, 0);

        if(answer == null) return new int[]{-1};
        return answer;
    }

    //해당 점수를 포기하느냐, 획득하느냐.
    static void dfs(int[] info, int[] lion, int remain, int idx){

        //끝까지 탐색을 마쳤을때, 조건 만족 시 answer에 lion 배열을 clone
        if(idx == 10){

            lion[10] = remain; //남은 n(배치수) 그대로 할당

            int apacheScore = 0;
            int lionScore = 0;

            for(int i = 0 ; i < 11 ; i++){

                if(info[i] == 0 && lion[i] == 0) continue;

                if(info[i] > lion[i]) apacheScore += 10 - i;
                else lionScore += 10 - i;

            }

            int diff = lionScore - apacheScore;

            //라이언이 이길 경우만
            if(diff > 0){

                if(diff > maxDiff){
                    maxDiff = diff;
                    answer = lion.clone();
                } else if(diff == maxDiff && isBetter(lion, answer)){
                    //점수차가 같다면 낮은 점수가 많은
                    answer = lion.clone();
                }

            }

            return;
        }

        /*
         * dfs : 현재 점수 획득하거나, 포기하거나.
         * - 획득 시 어피치가 맞힌 수보다 1 더 크게.
         * - 포기 시 0
         */
        int need = info[idx] + 1;

        if(remain >= need){
            lion[idx] = need;
            dfs(info, lion, remain - need, idx + 1);

            lion[idx] = 0; //아니면 포기로 백트래킹
        }

        //현재 점수 포기
        dfs(info, lion, remain, idx + 1);
    }

    static boolean isBetter(int[] current, int[] before){
        for(int i = 10 ; i >= 0 ; i--){
            if(current[i] != before[i]) return current[i] > before[i];
        }

        return false;
    }
}
