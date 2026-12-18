package week42;

public class MigrationByBinarySearch {
    public long solution(int n, int[] times) {
        long left = 0;
        long right = 0;

        for(int time : times) right = Math.max(right, time);
        right = right * n;

        while(left <= right){

            long mid = (left + right) / 2;

            if(isPossible(mid, times, n)) right = mid - 1;
            else left = mid + 1;
        }

        return left; //최소값
    }

    static boolean isPossible(long required, int[] times, int people){

        long count = 0;

        for(int time : times){

            count += required / time;
            //System.out.println("최대 : " + required);
            //System.out.println("count : " + count);

            if(count >= people) return true;
        }

        return false;

    }
}
