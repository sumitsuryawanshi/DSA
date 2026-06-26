package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Test10 {
    static void main() {
//        int[][] A1 = {
//                {0, 0},
//                {0, 0}
//        };
//        int[] B1 = {0, 0};
//        int[] C1 = {0, 1};
//
//        int[][] A2 = {
//                {0, 1},
//                {1, 0}
//        };
//        int[] B2 = {0, 0};
//        int[] C2 = {1, 1};
//
//        int[][] A = {
//                {0, 0, 1, 0, 0},
//                {0, 0, 0, 0, 0},
//                {0, 0, 0, 1, 0},
//                {1, 1, 0, 1, 1},
//                {0, 0, 0, 0, 0}
//        };
//        int[] B = {0, 4};
//        int[] C = {4, 4};
//
//        System.out.println(shortestPathInMaze(A,B,C));

        int A=4;
        int[][] B = {
                {1, 2, 1},
                {2, 3, 4},
                {1, 4, 3},
                {4, 3, 2},
                {1, 3, 10}
        };
        System.out.println(commutableIslands(A,B));
    }

    private static ArrayList<ArrayList<int[]>> graph;

    public static int commutableIslands(int vertex, int[][] edges){
        graph=new ArrayList<>();
        for(int i=0;i<vertex;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u=edge[0]-1;
            int v=edge[1]-1;
            int w=edge[2];

            graph.get(u).add(new int[]{u,v,w});
            graph.get(v).add(new int[]{v,u,w});
        }

        printGraph();

        PriorityQueue<int[]> priorityQueue=new PriorityQueue<>((a,b)->a[2]-b[2]);
        priorityQueue.add(new int[]{0,0,0});// start, end, weight
        boolean[] visited=new boolean[vertex];
        int cost=0;
        while(!priorityQueue.isEmpty()){
            int[] current=priorityQueue.poll();
            if(visited[current[1]]){
                continue;
            }
            visited[current[1]]=true;
            cost+=current[2];
            for(int[] nbr : graph.get(current[1])){
                if(!visited[nbr[1]]){
                    priorityQueue.add(nbr);
                }
            }
        }

        return cost;
    }

    private static void printGraph(){
        for(int i=0;i<graph.size();i++){
            System.out.print("Vertex : "+i+" -> ");
            for(int[] node : graph.get(i)){
                System.out.print(Arrays.toString(node) +" ");
            }
            System.out.println();
        }

    }

    public static int shortestPathInMaze(int[][] A, int[] B, int[] C) {
        int n = A.length;
        int m = A[0].length;
//                              up      down    left    right
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        PriorityQueue<int[]> priorityQueue = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        priorityQueue.add(new int[]{B[0], B[1], 0});

        int[][] dist = new int[n][m];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        dist[B[0]][B[1]] = 0;

        while (!priorityQueue.isEmpty()) {
            int[] current = priorityQueue.poll();
            if (current[0] == C[0] && current[1] == C[1]) {
                return current[2];
            }

            for (int[] direction : directions) {
                int r = current[0];
                int c = current[1];
                int steps=0;

//                Roll until hitting the wall.
                while (r + direction[0] >= 0 && r + direction[0] < n && c + direction[1] >= 0 && c + direction[1] < m && A[r + direction[0]][c + direction[1]] == 0) {
                    r+=direction[0];
                    c+=direction[1];
                    steps++;
                }

                if(current[2]+steps<dist[r][c]){
                    dist[r][c]=current[2]+steps;
                    priorityQueue.add(new int[]{r,c,dist[r][c]});
                }
            }
        }

        return dist[C[0]][C[1]]==Integer.MAX_VALUE?-1:dist[C[0]][C[1]];
    }
}
