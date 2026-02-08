import java.util.*;
class Solution {
    public int[] solution(int[] array, int[][] commands) {
        int[] answer = new int[commands.length];
        // 커맨드 순회
        for(int i = 0; i < commands.length; i++){
            List<Integer> lst = new ArrayList<>();
            // 리스트에 조건에 맞게 추가
            for(int j = commands[i][0] - 1; j < commands[i][1]; j++){
                lst.add(array[j]);
            }
            
            // 정렬
            Collections.sort(lst);
            // 해당 번째 숫자 정답배열에 추가
            answer[i] = lst.get(commands[i][2] - 1);
        }
        
        return answer;
    }
}