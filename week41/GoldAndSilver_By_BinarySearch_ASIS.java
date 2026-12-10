package week41;

public class GoldAndSilver_By_BinarySearch_ASIS {
        public long solution(int a, int b, int[] g, int[] s, int[] w, int[] t) {

            /*
             * 금 akg, 은 bkg 전달 필요
             * i번 도시에 g[i] kg, 은 s[i] kg, 가는데*(편도) t[i] 시간 걸리고 최대 w[i]kg
             * 금 akg, 은 bkg를 전달할 수 있는 가장 빠른 시간
             */

            /*
             * 최대 중량, 최소 시간을 기준으로 접근 x -> 혼합 전달 가능
             * 제한 시간을 X분으로 하였을때 모든 금, 은을 운반할 수 있는가?
             */

            long left = 0;
            long right = Long.MAX_VALUE;

            while(left <= right){
                long mid = (left + right) / 2;

                //가능하다면 소요 시간을 감소시킨다.
                if(isPossible(mid, a, b, g, s, w, t)) right = mid - 1;
                else left = mid + 1;

            }

            return left;
        }

        static boolean isPossible(long mid, int a, int b, int[] g, int[] s, int[] w, int[] t){

            long totalGold = 0;
            long totalSilver = 0;
            long totalWeight = 0;

            for(int i = 0 ; i < g.length ; i++){

                long count = mid / (2L * t[i]); //최대 운반 횟수는 주어진 시간을 왕복 횟수로 나눈다.

                if((mid % (2L * t[i])) >= t[i]){ //마지막 운반은 편도만으로도 운반 가능하기에, 나머지가 그 이상이면 한번 더 운반 가능
                    count++;
                }

                long capacity = count * w[i]; //최대 운반 가능 총 중량

                totalGold += Math.min(g[i], capacity); //금만 운반한다고 가정할때의 운반 총량
                totalSilver += Math.min(s[i], capacity); //은만 운반한다고 가정할때의 운반 총량
                totalWeight += Math.min((long) s[i] + g[i], capacity); //혼합 운반 시 운반 최대 총량

            }

            /*
             * 여기서 판별하는 것은 최종적으로 운반이 가능하냐는 것.
             */
            return totalGold >= a && totalSilver >= b && totalWeight >= (long) a + b;

        }
    }
