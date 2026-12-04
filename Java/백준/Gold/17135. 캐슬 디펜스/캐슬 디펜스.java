import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static int answer = 0;
    static int N;
    static int M;
    static int D;
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        D = Integer.parseInt(st.nextToken());

        // 격자판
        int[][] grid = new int[N][M];
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(bf.readLine());
            for(int j = 0; j < M; j++){
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        backtracking(0,3,0,grid, new HashSet<>());
        System.out.println(answer);
    }

    static void backtracking(int curr, int target, int next, int[][] grid, Set<Integer> archers){
        if(curr == target){
            int[][] clone = new int[N][M];
            for(int i = 0; i < N; i++){
                clone[i] = grid[i].clone();
            }

            answer = Math.max(answer, play(clone, archers));
            return;
        }

        for(int i = next; i < M; i++){
            archers.add(i);
            backtracking(curr + 1, target, i + 1, grid,archers);
            archers.remove(i);
        }
    }

    static int play(int[][] grid, Set<Integer> archers){
        int row = N;
        int cnt = 0;
        while(row > 0){
            boolean[][] shot = new boolean[N][M];
            for(int archer : archers){
                int min_len = Integer.MAX_VALUE;
                int min_col = Integer.MAX_VALUE;
                int min_row = Integer.MAX_VALUE;
                for(int i = row - 1; i >= 0; i--){
                    for(int j = 0; j < M; j++){
                        if(grid[i][j] == 0) continue;
                        int curr_len = Math.abs(row - i) + Math.abs(archer - j);
                        if(curr_len <= D){
                            if(min_len > curr_len){
                                min_len = curr_len;
                                min_col = j;
                                min_row = i;
                            }
                            if(min_len == curr_len){
                                if(min_col > j){
                                    min_col = j;
                                    min_row = i;
                                }
                            }
                        }
                    }
                }
                if (min_len != Integer.MAX_VALUE){
                    shot[min_row][min_col] = true;
                }
            }
            for(int i = 0; i < N; i++){
                for(int j = 0; j < M; j++){
                    if(shot[i][j]){
                        grid[i][j] = 0;
                        cnt += 1;
                    }
                }
            }
            row -= 1;
        }
        return cnt;
    }
}
