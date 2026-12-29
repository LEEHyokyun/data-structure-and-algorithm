package week44;

public class FriendsBlock_By_Simulation {
    static char[][] graph;
    static int count;

    public int solution(int m, int n, String[] board) {

        /*
         * 2*2 형태 보이면 사라짐(여러개 있으면 모두 삭제됨)
         * 지워지는 블록은 모두 몇개인지 반환
         */

        graph = new char[m][n];

        for(int i = 0 ; i < m ; i++){
            String input = board[i];

            for(int j = 0 ; j < n ; j++){
                graph[i][j] = input.charAt(j);
            }
        }

        /*
         * 제거할 영역을 찾는 과정
         * 실제로 제거하고 블록을 옮기는 과정
         * 을 분리하여 구현한다.
         */
        while(true){

            boolean[][] removed = new boolean[m][n];
            boolean found = false;

            for(int i = 0 ; i < m - 1 ; i++){
                for(int j = 0 ; j < n - 1 ; j++){

                    char current = graph[i][j];

                    if(current == ' ') continue;

                    if(current == graph[i][j+1] && current == graph[i+1][j] && current == graph[i+1][j+1]){
                        removed[i][j] = true;
                        removed[i][j+1] = true;
                        removed[i+1][j] = true;
                        removed[i+1][j+1] = true;

                        found = true;
                    }
                }
            }

            //제거 대상 없으면 break
            if(found == false) break;

            //제거 대상 = 덩어리가 아닌 각각 1개씩
            for(int i = 0 ; i < m ; i++){
                for(int j = 0 ; j < n ; j++){
                    if(removed[i][j]) {
                        graph[i][j] = ' ';
                        count++;
                    }
                }
            }

            /*
             * 열 별 -> 각 열에서 끝 행부터 0 인덱스까지 탐색
             * 제거하고 아래 채우기 + 위의 공간을 빈 공간으로
             */
            for(int j = 0 ; j < n ; j++){
                int emptyRow = m - 1;

                for(int i = m - 1 ; i >= 0 ; i--){
                    if(graph[i][j] != ' '){
                        //emptyRow 갱신 안되면 본인, 갱신되면 가장 그 위의 블록을 emptyRow로 대체
                        graph[emptyRow][j] = graph[i][j];
                        emptyRow--;
                    }else continue;
                }


                //마지막 남은 emptyRow = 빈공간 채우고 옮긴 마지막 블록의 위치 위
                while(emptyRow >= 0){
                    graph[emptyRow][j] = ' ';
                    emptyRow--;
                }
            }
        }

        return count;
    }
}
