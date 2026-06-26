package practice;

import java.util.Arrays;
import java.util.PriorityQueue;

public class Graph2 {
    static void main() {
        int[][] A = {
                {0, 0, 1, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 1, 0},
                {1, 1, 0, 1, 1},
                {0, 0, 0, 0, 0}
        };
        int[] B = {0, 4};
        int[] C = {4, 4};

        System.out.println(shortestMazeDistance(A,B,C));

    }

    private static int shortestMazeDistance(int[][] A, int[] B,int[] C){
        int n=A.length, m=A[0].length;
        int[][] dist=new int[n][m];
        for(int[] row : dist){
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        PriorityQueue<int[]> priorityQueue=new PriorityQueue<>((a,b)->a[2]-b[2]);
        priorityQueue.add(new int[]{B[0],B[1],0});
        dist[B[0]][B[1]]=0;

        int[][] directions= {{1,0},{0,1},{-1,0},{0,-1}};

        while(!priorityQueue.isEmpty()){
            int[] current=priorityQueue.poll();

//            Goal check: First time we poll the destination, it's the shortest path
            if (current[0] == C[0] && current[1] == C[1]){
                return current[2];
            }

            for(int[] dir : directions){
                int r=current[0];
                int c=current[1];
                int steps=0;

                while(r+dir[0]>=0 && r+dir[0]<n && c+dir[1]>=0 && c+dir[1]<m && A[r+dir[0]][c+dir[1]]==0){
                    r+=dir[0];
                    c+=dir[1];
                    steps++;
                }

                if(current[2]+steps<dist[r][c]){
                    dist[r][c]=current[2]+steps;
                    priorityQueue.add(new int[]{r, c, dist[r][c]});
                }
            }
        }

        return dist[C[0]][C[1]] ==Integer.MAX_VALUE?-1:dist[C[0]][C[1]];
    }
}
