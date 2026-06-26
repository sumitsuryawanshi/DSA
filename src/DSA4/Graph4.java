package DSA4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class Graph4 {
    static class Edge{
        int u, v, cost;
        public Edge(int u, int v, int cost){
            this.u=u;
            this.v=v;
            this.cost=cost;
        }

        @Override
        public String toString() {
            return "Edge{" +
                    "u=" + u +
                    ", v=" + v +
                    ", cost=" + cost +
                    '}';
        }
    }
    static void main(String[] args) {
//        int A = 4;

        // Matrix B represented as a 2D integer array
//        int[][] B = {
//                {1, 2, 1},
//                {2, 3, 4},
//                {1, 4, 3},
//                {4, 3, 2},
//                {1, 3, 10}
//        };



//        System.out.println(minPath(A,B));

//        int A = 6;
//        int[][] B = {{2, 5, 1},
//                {1, 3, 1},
//                {0, 5, 2},
//                {0, 2, 2} ,
//                {1, 4, 1},
//                {0, 1, 1}};
//        int C=3;
//        int D=2;
//        System.out.println(shortestPath(A,B,C,D));
        int A=6;
        int[][] B = {
                {0, 4, 9},
                {3, 4, 6},
                {1, 2, 1},
                {2, 5, 1},
                {2, 4, 5},
                {0, 3, 7},
                {0, 1, 1},
                {4, 5, 7},
                {0, 5, 1}
        };
        int C=4;
        System.out.println(Arrays.toString(dijkastra(A,B,C)));
        print();

    }

    static class DHelper{
        int source, wsf;
        public DHelper(int source, int wsf){
            this.source=source;
            this.wsf=wsf;
        }

        @Override
        public String toString() {
            return "DHelper{" +
                    "source=" + source +
                    ", wsf=" + wsf +
                    '}';
        }
    }

    public static int[] dijkastra(int vertex, int[][] edges, int source) {
        graph=new ArrayList<>();
        for(int i=0;i<vertex;i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u=edge[0];
            int v=edge[1];
            int w=edge[2];

            graph.get(u).add(new Edge(u,v,w));
            graph.get(v).add(new Edge(v,u,w));
        }

        int[] ans=new int[vertex];
        Arrays.fill(ans,Integer.MAX_VALUE);
        boolean[] vis=new boolean[vertex];

        PriorityQueue<DHelper> priorityQueue=new PriorityQueue<>(Comparator.comparingInt(d->d.wsf));
        priorityQueue.add(new DHelper(source,0));

        while(!priorityQueue.isEmpty()){
            DHelper curr=priorityQueue.poll();
            if(vis[curr.source]){
                continue;
            }
            vis[curr.source]=true;
            ans[curr.source]= curr.wsf;
            for(Edge nbr : graph.get(curr.source)){
                if(!vis[nbr.v]){
                    priorityQueue.add(new DHelper(nbr.v,curr.wsf+nbr.cost));
                }
            }
        }
        return ans;
    }

    public static int shortestPath(int vertex, int[][] edges, int source, int destination){
        graph=new ArrayList<>();
        for(int i=0;i<vertex;i++){
            graph.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u=edge[0];
            int v=edge[1];
            int w=edge[2];

            graph.get(u).add(new Edge(u,v,w));
            graph.get(v).add(new Edge(v,u,w));
        }
        boolean[] vis=new boolean[vertex];
        PriorityQueue<Edge> priorityQueue=new PriorityQueue<>(Comparator.comparingInt(e->e.cost));
        priorityQueue.add(new Edge(0,source,0));

        while(!priorityQueue.isEmpty()){
            Edge curr=priorityQueue.poll();
            if(curr.v==destination){
                return curr.cost;
            }
            vis[curr.v]=true;
            for(Edge nbr : graph.get(curr.v)){
                if(!vis[nbr.v]){
                    priorityQueue.add(new Edge(nbr.u,nbr.v,nbr.cost+curr.cost));
                }
            }
        }
        return -1;
    }

    private static ArrayList<ArrayList<Edge>> graph;
    public static int minPath(int vertex, int[][] edges){
        graph=new ArrayList<>();
        for(int i=0;i<vertex;i++){
            graph.add(new ArrayList<>());
        }
//        Vertex : 0 -> Edge{u=0, v=1, cost=1}Edge{u=0, v=3, cost=3}Edge{u=0, v=2, cost=10}
//        Vertex : 1 -> Edge{u=1, v=0, cost=1}Edge{u=1, v=2, cost=4}
//        Vertex : 2 -> Edge{u=2, v=1, cost=4}Edge{u=2, v=3, cost=2}Edge{u=2, v=0, cost=10}
//        Vertex : 3 -> Edge{u=3, v=0, cost=3}Edge{u=3, v=2, cost=2}

        for(int[] edge : edges){
            int u=edge[0]-1;
            int v=edge[1]-1;
            int w=edge[2];

            graph.get(u).add(new Edge(u,v,w));
            graph.get(v).add(new Edge(v,u,w));

        }

        boolean[] vis=new boolean[vertex];
        PriorityQueue<Edge> priorityQueue=new PriorityQueue<>(Comparator.comparingInt(e->e.cost));
        priorityQueue.add(new Edge(0,0,0));
        int cost=0;

        while(!priorityQueue.isEmpty()){
            Edge curr=priorityQueue.poll();
            if(vis[curr.v]){
                continue;
            }
            vis[curr.v]=true;
            cost+= curr.cost;
            for(Edge nbr : graph.get(curr.v)){
                if(!vis[nbr.v]){
                    priorityQueue.add(nbr);
                }
            }
        }
        return cost;
    }

    private static void print(){
        for(int i=0;i<graph.size();i++){
            ArrayList<Edge> edges=graph.get(i);
            System.out.print("Vertex : "+i +" -> ");

            for(Edge edge : edges){
                System.out.print(edge);
            }
            System.out.println();
        }
    }
}
