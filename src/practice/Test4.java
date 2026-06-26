package practice;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Test4 {
    static void main() {
        int[][] A = {{0, 0, 0},
                     {0, 1, 0},
                     {0, 0, 0}};

        System.out.println(uniquePaths(A));
    }

    public static int uniquePaths(int[][] A) {
        int n = A.length;
        int m = A[0].length;
        if(A[0][0]==1 || A[n-1][m-1]==1){
            return 0;
        }
        int[][] directions={{1,0},{0,1}};
        Queue<int[]> queue=new LinkedList<>();
        queue.add(new int[]{0,0});// row and column
        int pathCount=0;

        while(!queue.isEmpty()){
            int[] current= queue.poll();
            int r=current[0];
            int c=current[1];
            if(r==n-1 && c==m-1){
                pathCount++;
                continue;
            }
            for(int[] direction : directions){
                int nr=r+direction[0];
                int nc=c+direction[1];
                if(nr>=0 && nr<n && nc>=0 && nc<m && A[nr][nc]==0){
                    queue.add(new int[]{nr,nc});
                }
            }
        }
        return pathCount;
    }

}
