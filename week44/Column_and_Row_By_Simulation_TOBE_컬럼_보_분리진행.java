package week44;

import java.util.ArrayList;
import java.util.List;

public class Column_and_Row_By_Simulation_TOBE_컬럼_보_분리진행 {
    static boolean[][] column;
    static boolean[][] row;

    public int[][] solution(int n, int[][] build_frame) {

        //0 ~ n
        column = new boolean[n+1][n+1];
        row = new boolean[n+1][n+1];

        /*
         * [x,y,a,b]
         * a -> 구조물(0 : 기둥/1 : 보)
         * b -> 동작(0 : 삭제/1 : 설치)
         * 행동을 하고 불가능하면 원복하는 방식으로 진행한다(설치만 있으면 모르는데, 삭제까지 있기에 이를 고려해서 일괄 적용).
         */

        for(int[] bf : build_frame){

            int x = bf[0];
            int y = bf[1];
            int item = bf[2];
            int plan = bf[3];

            //기둥 설치
            if(item == 0 && plan == 1) {
                column[x][y] = true;

                if(!isColumnPossible(n, x, y)) column[x][y] = false;
            }
            //보 설치
            else if(item == 1 && plan == 1){
                row[x][y] = true;

                if(!isRowPossible(n, x, y)) row[x][y] = false;
            }
            //기둥 삭제
            else if(item == 0 && plan == 0){
                column[x][y] = false;

                if(!isAllPossible(n, x, y)) column[x][y] = true;
            }
            //보 삭제
            else if(item == 1 && plan == 0){
                row[x][y] = false;

                if(!isAllPossible(n, x, y)) row[x][y] = true;
            }
        }

        List<int[]> list = new ArrayList<>();

        for(int x = 0 ; x <= n ; x++){
            for(int y = 0 ; y <= n ; y++){

                //x,y같으면 기둥이 보보다 앞선다.
                if(column[x][y]) list.add(new int[]{x,y,0});
                if(row[x][y]) list.add(new int[]{x,y,1});

            }
        }

        return list.toArray(new int[list.size()][3]);
    }

    //기둥 : 바닥 위에 있거나 보의 한쪽 끝 부분에 있거나 다른 기둥 위에 있거나
    static boolean isColumnPossible(int n, int x, int y){
        return y == 0 || (y > 0 && column[x][y-1]) || row[x][y] || (x > 0 && row[x-1][y]);
    }

    //보 : 한쪽 끝 부분이 기둥 위에 있거나, 양 쪽 끝이 보로 둘러싸여 있거나
    static boolean isRowPossible(int n, int x, int y){
        return (y > 0 && column[x][y-1]) || (y > 0 && column[x+1][y-1]) || (x > 0 && x < n + 1 && row[x-1][y] && row[x+1][y]);
    }

    static boolean isAllPossible(int n, int x, int y){
        for(int cx = 0 ; cx <= n ; cx++){
            for(int cy = 0 ; cy <= n ; cy++){

                //기둥 검사
                if(column[cx][cy] && !isColumnPossible(n, cx,cy)) return false;
                //보 검사
                if(row[cx][cy] && !isRowPossible(n, cx,cy)) return false;
            }
        }

        return true;
    }
}
