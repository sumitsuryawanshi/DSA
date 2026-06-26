package practice;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Test5 {

    static void main() {
        int A = 5;

        // B = 2D array of edges
        int[][] B = {
                {1, 2},
                {2, 3},
                {3, 4},
                {4, 5}
        };

        System.out.println(solve(A,B));
    }
    private static ArrayList<ArrayList<Integer>> graph;
    public static int solve(int vertex, int[][] edges){
        graph=new ArrayList<>();

        for(int i=0;i<=vertex;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            graph.get(edge[0]).add(edge[1]);
        }

        boolean[] vis=new boolean[vertex+1];
//        return dfs(1,vertex,vis)?1:0;
        return bsf(1,vertex,vis)?1:0;
    }

    private static boolean dfs(int start, int target, boolean[] vis){
        if(start==target){
            return  true;
        }
        vis[start]=true;
        for(int nbr : graph.get(start)){
            if(!vis[nbr] && dfs(nbr,target,vis)){
                return true;
            }
        }
        return false;
    }

    private static boolean bsf(int start, int target, boolean[] vis){
        Queue<Integer> queue=new LinkedList<>();
        queue.add(start);
        vis[start]=true;

        while(!queue.isEmpty()){
            int remove=queue.poll();
            if(remove==target){
                return true;
            }
            for(int nbr : graph.get(remove)){
                if(!vis[nbr]){
                    vis[nbr]=true;
                    queue.add(nbr);
                }
            }
        }
        return false;
    }
}
