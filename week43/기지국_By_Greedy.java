package week43;

public class 기지국_By_Greedy {
    public int solution(int n, int[] stations, int w) {

        /*
         * w -> 1개의 기지국이 커버하는 거리는 2 * w + 1
         */
        int answer = 0;
        int initial = 1; //최초 기지국 설치 가정
        int coverage = w * 2 + 1;

        for(int station : stations){

            int left = station - w; //본인 제외 거기까지 커버 가능한 지점
            int right = station + w; //본인 제외 거기까지 커버 가능한 지점

            int length = left - initial; //남아있는 커버가 필요한 구간

            //station이 1까지 커버되면 고려할 필요 없음
            //올림
            if(length > 0) {
                //System.out.println("필요 기지국 수 : " + Math.ceil((double) length / coverage));
                answer += Math.ceil((double) length / coverage);
            }

            initial = right + 1;
        }

        //마지막 기지 이후
        if(initial <= n)
            answer += Math.ceil((double) (n - initial + 1) / coverage);

        return answer;
    }
}
