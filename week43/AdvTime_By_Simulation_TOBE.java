package week43;

public class AdvTime_By_Simulation_TOBE {
    public String solution(String play_time, String adv_time, String[] logs) {
        int playTime = toSeconds(play_time);
        int advTime = toSeconds(adv_time);

        int[] timeline = new int[playTime + 1];

        for(String log : logs){
            String[] times = log.split("-");

            int start = toSeconds(times[0]);
            int end = toSeconds(times[1]);

            timeline[start]++;
            timeline[end]--;
        }

        long[] sum = new long[playTime + 1];
        int viewers = 0;

        /*
         * 1차 누적 : 누적 시청자 + 누적 시청 시간
         */
        for(int i = 0 ; i < playTime ; i++){
            viewers += timeline[i];
            sum[i+1] = sum[i] + viewers;
        }

        long max = -1;
        int answer = 0;

        for(int i = 0 ; i <= playTime - advTime ; i++){
            long total = sum[i + advTime] - sum[i];

            if(total > max){
                max = total;
                answer = i;
            }
        }

        //HH:MM:SS
        return String.format("%02d:%02d:%02d", answer / 3600, (answer % 3600) / 60, answer % 60);
    }

    static int toSeconds(String time){

        String[] t = time.split(":");

        return Integer.parseInt(t[0]) * 3600 +
                Integer.parseInt(t[1]) * 60 +
                Integer.parseInt(t[2])
                ;

    }
}
