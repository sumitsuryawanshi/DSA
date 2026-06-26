package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Graph3 {
    static void main() {
        // A: Number of vertices
//        int A = 6;

        // B: 2D Array representing the edges [u, v, weight]
//        int[][] B = {
//                {0, 4, 9},
//                {3, 4, 6},
//                {1, 2, 1},
//                {2, 5, 1},
//                {2, 4, 5},
//                {0, 3, 7},
//                {0, 1, 1},
//                {4, 5, 7},
//                {0, 5, 1}
//        };

        // C: Start node or parameter
//        int C = 4;
//        System.out.println(Arrays.toString(dijkastras(A,B,C)));

        // A: Number of vertices (3 nodes)
        int A = 3;

        // B: 2D Array of edges where each sub-array is {u, v, weight}
        int[][] B = {
                {1, 2, 14},
                {2, 3, 7},
                {3, 1, 2}
        };
        System.out.println(minConstructionCost(A,B));

    }
    private static ArrayList<ArrayList<int[]>> graph;

    private static int minConstructionCost(int vertex, int[][] edges){
        graph=new ArrayList<>();
        for(int i=0;i<vertex;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u=edge[0]-1;
            int v=edge[1]-1;
            int c=edge[2];

            graph.get(u).add(new int[]{u,v,c});
            graph.get(v).add(new int[]{v,u,c});
        }
        print();
        boolean[] vis=new boolean[vertex];
        PriorityQueue<int[]> priorityQueue=new PriorityQueue<>((a,b)->a[2]-b[2]);
        priorityQueue.add(new int[]{0,0,0});
        int cost=0;

        while(!priorityQueue.isEmpty()){
            int[] current=priorityQueue.poll();
            if(vis[current[1]]){
                continue;
            }
            vis[current[1]]=true;
            cost+=current[2];
            for(int[] nbr : graph.get(current[1])){
                if(!vis[nbr[1]]){
                    priorityQueue.add(nbr);
                }
            }
        }
        return cost;
    }

    private static int[] dijkastras(int vertex, int[][] edges, int source){
        graph=new ArrayList<>();
        for(int i=0;i<vertex;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u=edge[0];
            int v=edge[1];
            int w=edge[2];

            graph.get(u).add(new int[]{u,v,w});
            graph.get(v).add(new int[]{v,u,w});
        }
        print();
        PriorityQueue<int[]> priorityQueue=new PriorityQueue<>((a,b)->a[1]-b[1]);
        priorityQueue.add(new int[]{source,0});// source and wsf
        boolean[] vis=new boolean[vertex];
        int[] result=new int[vertex];
        Arrays.fill(result,Integer.MAX_VALUE);

        while(!priorityQueue.isEmpty()){
            int[] current=priorityQueue.poll();
            int src=current[0];
            int wsf=current[1];
            if(vis[src]){
                continue;
            }
            vis[src]=true;
            result[src]=wsf;
            for(int[] nbr : graph.get(src)){
                if(!vis[nbr[1]]){
                    priorityQueue.add(new int[]{nbr[1],wsf+nbr[2]});
                }
            }
        }
        for(int i=0;i<vertex;i++){
            if(result[i]==Integer.MAX_VALUE){
                result[i]=-1;
            }
        }

        return result;
    }
    private static void print(){
        for(int i=0;i<graph.size();i++){
            System.out.print("Vertex "+i+" : ");
            for(int[] nbr : graph.get(i)){
                System.out.print(Arrays.toString(nbr));
            }
            System.out.println();
        }
    }
}
