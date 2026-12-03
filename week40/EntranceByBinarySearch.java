package week40;

public class EntranceByBinarySearch {
    public long solution(int n, int[] times) {

        long left = 1;
        long right = 0;

        for(int time : times){
            right = Math.max(time, right);
        }

        right = right * n;

        while(left <= right){

            long mid = (left + right) / 2;

            if(isPossible(mid, times, n)) right = mid -1;
            else left = mid + 1;

        }

        return left;
    }

    static boolean isPossible(long targetTime, int[] times, int n){

        long count = 0;

        for(int time : times){
            count += targetTime / time;

            if(count >= n) return true;
        }

        return false;
    }
}
