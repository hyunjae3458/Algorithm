import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Array;
import java.util.*;

public class Main {
    static int answer= Integer.MAX_VALUE;
    static int N;
    static int M;
    static int[] dxs = {1,0,-1,0};
    static int[] dys = {0,1,0,-1};
    static int blanks;
    static class Node{
        int x;
        int y;
        int time;
        Node(int x, int y, int time){
            this.x = x;
            this.y = y;
            this.time = time;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        // 연구실 좌표
        int[][] grid = new int[N][N];
        // 최초 바이러스 좌표들
        List<int[]> virus = new ArrayList<>();
        for(int i = 0; i < N; i++){
            st = new StringTokenizer(bf.readLine());
            for(int j = 0; j < N; j++){
                grid[i][j] = Integer.parseInt(st.nextToken());
                if(grid[i][j] == 2){
                    virus.add(new int[]{i,j});
                }
                if(grid[i][j] == 0){
                    blanks += 1;
                }
            }
        }

        backtracking(0,M,0,grid, virus, new HashSet<>());

        if(answer == Integer.MAX_VALUE) System.out.println(-1);
        else System.out.println(answer);
    }

    static void backtracking(int curr, int target, int next, int[][] grid, List<int[]> virus, Set<int[]> active){
        if(curr == target){
            // 감염시간 좌표
            int[][] dp = new int[N][N];
            for(int i = 0; i < N; i++){
                Arrays.fill(dp[i], Integer.MAX_VALUE);
            }

            int leftBlank = bfs(grid, dp, active, blanks);
            if(leftBlank > 0) return;

            int max = 0;
            for(int i = 0; i < N; i++){
                for(int j = 0; j < N; j++){
                    if(grid[i][j] == 0){
                        max = Math.max(max, dp[i][j]);
                    }
                }
            }
            answer = Math.min(answer, max);
            return;
        }

        for(int i = next; i < virus.size(); i++){
            active.add(virus.get(i));
            backtracking(curr + 1, target, i + 1, grid, virus, active);
            active.remove(virus.get(i));
        }
    }

    static int bfs(int[][] grid, int[][] dp, Set<int[]> active, int blankCnt){
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.time, b.time));
        for(int[] a : active){
            pq.add(new Node(a[0],a[1],0));
            dp[a[0]][a[1]] = 0;
        }

        while(!pq.isEmpty()){
            Node curr = pq.poll();
            int x = curr.x;
            int y = curr.y;
            int time = curr.time;

            if(dp[x][y] < time) continue;

            for(int i = 0; i < 4; i++){
                int nx = x + dxs[i];
                int ny = y + dys[i];
                if(!inRange(nx,ny) || grid[nx][ny] == 1) continue;

                if(grid[nx][ny] == 0 && dp[nx][ny] == Integer.MAX_VALUE) blankCnt -= 1;
                if(dp[nx][ny] > time + 1){
                    dp[nx][ny] = time + 1;
                    pq.add(new Node(nx,ny,time + 1));
                }
            }
        }
        return blankCnt;
    }

    static boolean inRange(int nx, int ny){
        return nx >= 0 && nx < N && ny >= 0 && ny < N;
    }

}
