package DSA4;

import java.util.*;

public class Graph2 {

    static class Pair{
        int vertex, dist;
        public Pair(int vertex, int dist){
            this.vertex=vertex;
            this.dist=dist;
        }
    }
    static void main(String[] args) {

//        int A = 6;
//        int[][] B = {
//        {2, 5, 1},
//        {1, 3, 1},
//        {0, 5, 2},
//        {0, 2, 2},
//        {1, 4, 1},
//        {0, 1, 1}};
//        int C = 3;
//        int D = 2;
//
//        System.out.println(solve(A,B,C,D));

//        char[][] A = {
//                {'X', 'X', 'X', 'X'},
//                {'X', 'O', 'O', 'X'},
//                {'X', 'X', 'O', 'X'},
//                {'X', 'O', 'X', 'X'}
//        };

//        char[][] A = {
//                {'X', 'O', 'O', 'O', 'O', 'O', 'O', 'X'},
//                {'X', 'X', 'O', 'O', 'X', 'O', 'O', 'X'},
//                {'O', 'X', 'X', 'O', 'X', 'O', 'X', 'X'}
//        };
//
//        ArrayList<ArrayList<Character>> input=new ArrayList<>();
//        for(char[] a : A){
//            ArrayList<Character> current=new ArrayList<>();
//            for(char ch : a){
//                current.add(ch);
//            }
//            input.add(current);
//        }
//        print(input);
//        System.out.println();
//        captureRegion(input);

//        String[] A = {
//                "0XX",
//                "X0O",
//                "0XX"
//        };
//        String[] A = {
//                "XX", "XO", "XO", "OX", "XO",
//                "OO", "OX", "OO", "XX", "XO"
//        };
//
//        System.out.println(blackShapeCount(A));

//        int A = 17;
//        int B = 14;
//        int C = 1;
//        int D = 5;
//        int E = 11;
//        int F = 4;
//
//        System.out.println(knightOnChessBoard(A,B,C,D,E,F));

//        int[][] A={{0,0},{0,0}};
//        int[] B={0,0};
//        int[] C={0,1};
        int[][] A = {
                {0, 0, 0, 0, 0},
                {0, 1, 1, 1, 0},
                {0, 0, 0, 0, 0}
                };
        int[] B = {0, 0}; //(Start)
        int[] C = {2, 0}; //(Destination)
        System.out.println(mazeShortestDistance(A,B,C));
    }

    private static int mazeShortestDistance(int[][] A, int[] B, int[] C){
        int n=A.length;
        int m=A[0].length;
        int[][] distance=new int[n][m];
        for(int[] row : distance){
            Arrays.fill(row,Integer.MAX_VALUE);
        }
        PriorityQueue<int[]> priorityQueue=new PriorityQueue<>((a,b)->a[2]-b[2]);

        priorityQueue.offer(new int[]{B[0],B[1],0});
        distance[B[0]][B[1]]=0;

        int[][] directions={{1,0},{-1,0},{0,-1},{0,1}};
        while (!priorityQueue.isEmpty()){
            int[] curr=priorityQueue.poll();
            int r=curr[0], c=curr[1], d=curr[2];
            if(curr[0]==C[0] && curr[1]==C[1]){
                return curr[2];
            }
            for(int[] direction : directions){
                int nr=r;
                int nc=c;
                int steps=0;
//                Roll until hitting the wall or boundary
                while(nr+direction[0]>=0 && nr+direction[0]<n && nc+direction[1]>=0 && nc+direction[1]<m && A[nr+direction[0]][nc+direction[1]]==0){
                    nr+=direction[0];
                    nc+=direction[1];
                    steps++;
                }
//                If new stopping position is better, then update the priority queue.
                if(distance[r][c]+steps<distance[nr][nc]){
                    distance[nr][nc]=distance[r][c]+steps;
                    priorityQueue.offer(new int[]{nr, nc, distance[nr][nc]});
                }
            }

        }
        return distance[C[0]][C[1]]==Integer.MAX_VALUE?-1:distance[C[0]][C[1]];
    }

    private static int[][] directions={{-2,1},{-1,2},{1,2},{2,1},{2,-1},{1,-2},{-1,-2},{-2,-1}};

    static class Point{
        int x, y, steps;
        public Point(int x, int y, int steps){
            this.x=x;
            this.y=y;
            this.steps=steps;
        }
    }

    private static int knightOnChessBoard(int A, int B, int C, int D, int E, int F){
        int startX=C-1;
        int startY=D-1;
        int endX=E-1;
        int endY=F-1;

        if(startX==endX && startY==endY){
            return 0;
        }

        boolean[][] vis=new boolean[A][B];
        Queue<Point> queue=new LinkedList<>();

        queue.add(new Point(startX,startY,0));
        vis[startX][startY]=true;

        while(!queue.isEmpty()){
            Point rem=queue.poll();
            int currX= rem.x;
            int currY= rem.y;

            for(int[] direction : directions){
                int newX=currX+direction[0];
                int newY=currY+direction[1];
                if(newX==endX && newY==endY){
                    return rem.steps+1;
                }
                if(newX>=0 && newX<A && newY>=0 && newY<B && !vis[newX][newY]){
                    queue.add(new Point(newX, newY, rem.steps+1));
                    vis[newX][newY]=true;
                }
            }
        }
        return -1;
    }





//    private static int[][] directions={{1,0},{-1,0},{0,-1},{0,1}};

    private static int blackShapeCount(String[] A){
        int n=A.length;
        int m=A[0].length();

        boolean[][] vis=new boolean[n][m];
        int shapeCount=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(A[i].charAt(j)=='X' && !vis[i][j]){
                    shapeCount++;
                    shapeCountDfs(A,i,j,n,m,vis);
                }
            }
        }
        return shapeCount;
    }

    public static void shapeCountDfs(String[] A, int i, int j,int n, int m, boolean[][] vis){
        if(i<0 || i>=n || j<0 || j>=m || A[i].charAt(j)!='X' || vis[i][j]){
            return;
        }
        vis[i][j]=true;
        for(int[] d: directions){
            shapeCountDfs(A,i+d[0],j+d[1],n,m,vis);
        }
    }

    public static void captureRegion(ArrayList<ArrayList<Character>> A){
        int n=A.size();// row
        int m=A.get(0).size();// col

//        Check left and right boundaries.
        for(int i=0;i<n;i++){
            if(A.get(i).get(0)=='O'){
                captureBoardDfs(A,i,0);
            }
            if(A.get(i).get(m-1)=='O'){
                captureBoardDfs(A,i,m-1);
            }
        }

//        Check top and bottom boundaries.
        for(int j=0;j<m;j++){
            if(A.get(0).get(j)=='O'){
                captureBoardDfs(A,0,j);
            }
            if(A.get(n-1).get(j)=='O'){
                captureBoardDfs(A,n-1,j);
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(A.get(i).get(j)=='O'){
                    A.get(i).set(j,'X');
                }else if(A.get(i).get(j)=='T'){
                    A.get(i).set(j,'O');
                }
            }
        }
        print(A);
    }

    private static void captureBoardDfs(ArrayList<ArrayList<Character>> A,int r, int c){
        int n=A.size();
        int m=A.get(0).size();

        if(r<0 || r>=n || c<0 || c>=m || A.get(r).get(c)!='O'){
            return;
        }

        A.get(r).set(c,'T');

        for(int[] direction : directions){
            int x=r+direction[0];
            int y=c+direction[1];
            captureBoardDfs(A,x,y);
        }
    }



    public static String validPath(int X, int Y, int N, int R, int[] A, int[] B){
        boolean[][] isBlocked=new boolean[X+1][Y+1];

        for(int i=0;i<=X;i++){
            for(int j=0;j<=Y;j++){
                for(int k=0;k<N;k++){
                    int centerX=A[k];
                    int centerY=B[k];
                    long distance=(long)(i-centerX)*(i-centerX)+(long)(j-centerY)*(j-centerY);
                    if(distance<=(long)R*R){
                        isBlocked[i][j]=true;
                        break;// cell is blocked move to next co-ordinate.
                    }
                }
            }
        }
//        If start and end is blocked.
        if(isBlocked[0][0] || isBlocked[X][Y]){
            return "NO";
        }
        return validPathBsf(X,Y,isBlocked);
    }

    private static String validPathBsf(int x, int y, boolean[][] isBlocked){
        int[][] directions={{ -1, -1 }, { 0, -1 }, { 1, -1 }, { 1, 0 }, { 1, 1 }, { 0, 1 }, { -1, 1 }, { -1, 0 }};
        boolean[][] vis=new boolean[x+1][y+1];
        Queue<int[]> queue=new LinkedList<>();
        queue.add(new int[]{0,0});
        vis[0][0]=true;
        while(!queue.isEmpty()){
            int[] rem=queue.poll();
            int currX=rem[0];
            int currY=rem[1];

            if(currX==x && currY==y){
                return "YES";
            }

            for(int[] direction : directions){
                int nextX=currX+direction[0];
                int nextY=currY+direction[1];

                if(nextX>=0 && nextX<=x && nextY>=0 && nextY<=y && !isBlocked[nextX][nextY] && !vis[nextX][nextY]){
                    vis[nextX][nextY]=true;
                    queue.add(new int[]{nextX,nextY});
                }
            }
        }
        return "NO";
    }



    private static List<List<Integer>> graph;

    public static int solve(int vertex, int[][] edges, int source, int destination) {

        graph=new ArrayList<>();

        for(int i=0;i<vertex;i++) {
            graph.add(new ArrayList<>());
        }

        for(int[] edge:edges) {
            int u=edge[0];
            int v=edge[1];
            int w=edge[2];
            if(w==1) {
                addEdge(u, v);
            }
            if(w==2) {
                graph.add(new ArrayList<>());
                addEdge(u, vertex);
                addEdge(vertex, v);
                vertex++;
            }
        }
        print();
        return anotherBSF(source,destination,vertex);
    }

    private static void addEdge(int u, int v) {
        graph.get(u).add(v);
        graph.get(v).add(u);
    }


    private static int anotherBSF(int source, int destination, int vertex) {
        boolean[] vis=new boolean[vertex];
        vis[source]=true;
        Queue<int[]> queue=new LinkedList<>();
        queue.add(new int[]{source, 0});

        while(!queue.isEmpty()) {
            int[] rem=queue.poll();
            if(rem[0]==destination) {
                return rem[1];
            }
            for(int nbr:graph.get(rem[0])) {
                if(!vis[nbr]) {
                    vis[nbr]=true;
                    queue.add(new int[]{nbr, rem[1]+1});
                }
            }
        }
        return -1;
    }


    private static void print(){
        for(int i=0;i<graph.size();i++){
            System.out.print("Vertex : "+i+" -> ");
            for(int nbr : graph.get(i)){
                System.out.print(nbr+" ");
            }
            System.out.println();
        }

    }

    private static void print(ArrayList<ArrayList<Character>> A){
        for(ArrayList<Character> a : A){
            for(char ch : a){
                System.out.print(ch+" ");
            }
            System.out.println();
        }
    }
}
