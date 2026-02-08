import java.util.*;
class Solution {
    public int solution(int[] citations) {
        Arrays.sort(citations);
        int answer = 0;
        
        int max = citations[citations.length - 1];
        List<Integer> lst = new ArrayList<>();
        for(int i = 0; i <= max; i++){
            
            int cnt = 0;
            int notCnt = 0;
            for(int num : citations){
                if(num >= i) cnt += 1;
                else notCnt += 1;
            }
            if(cnt >= i && notCnt <= i) {
                lst.add(i);
            }
        }
        answer = Collections.max(lst);
        
        return answer;
    }
}