package week44;

import java.util.ArrayList;
import java.util.List;

public class Column_and_Row_By_Simulation_ASIS_컬럼_보_동시진행 {
    static int[][] graph;

    public int[][] solution(int n, int[][] build_frame) {

        //0 ~ n
        graph = new int[n+1][n+1];

        /*
         * [x,y,a,b]
         * a -> 구조물(0 : 기둥/1 : 보)
         * b -> 동작(0 : 삭제/1 : 설치)
         */
        List<int[]> list = new ArrayList<>();

        for(int[] bf : build_frame){

            int x = bf[0];
            int y = bf[1];
            int item = bf[2];
            int plan = bf[3];

            //기둥일때
            if(item == 0 && isColumnPossible(n, x,y,plan)) list.add(new int[]{x,y,0});
                //보일때
            else if(item == 1 && isRowPossible(n, x,y,plan)) list.add(new int[]{x,y,1});

        }

        int[][] answer = new int[list.size()][3];
        for(int i = 0 ; i < list.size() ; i++) answer[i] = list.get(i);

        return answer;
    }

    //기둥 : 바닥 위에 있거나 보의 한쪽 끝 부분에 있거나 다른 기둥 위에 있거나
    static boolean isColumnPossible(int n, int x, int y, int plan){
        //0 : 삭제, 1 : 설치
        if(plan == 0){
            /*
             * 기둥 삭제 시 보의 한쪽 끝이 뚫리거나, 위의 기둥이 있어서 뜨게 되는 경우 불가
             */
            if(y + 1 <= n && graph[x][y+1] == 0) return false;
            if(y + 1 <= n && graph[x][y+1] == 1 && graph[x+1][y+1]== 1) return false;
        }else {
            if(y == 0) return true;
            if(y -1 >= 0 && (graph[x][y-1] == 0 || graph[x][y-1] == 1)) return true;
        }

        return false;
    }

    //보 : 한쪽 끝 부분이 기둥 위에 있거나, 양 쪽 끝이 보로 둘러싸여 있거나
    static boolean isRowPossible(int n, int x, int y, int plan){
        //0 : 삭제, 1 : 설치
        if(plan == 0){
            /*
             * 보 삭제 시 양 옆 보가 보로 연결되어있고 이 중 한쪽이 붕 뜰 경우
             */
            if(x - 2 >= 0 && (graph[x-1][y] == 1 && graph[x-2][y] == 1)) return false;
        }else {
            if(x - 1 >= 0 && (graph[x-1][y] == 1 && graph[x+1][y] == 1)) return true;
            if(x - 1 >= 0 && y + 1 <= n && (graph[x-1][y] == 0 || graph[x-1][y+1] == 0)) return true;
        }

        return false;
    }
}
