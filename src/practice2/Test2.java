package practice2;

import javax.management.Query;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Test2 {
    static void main() {
//        int[] A={3, 4, 1, 6, 2};
//        System.out.println(solve(A));
//        System.out.println(countMinSquares(6));

//        int A=2;
//        int B=4;
//        System.out.println(solve(A,B));
//        int[] A={6, 10, 12};
//        int[] B={1,2,3};
//        int C=5;
//        System.out.println(solve(A,B,C));


        int[][] testMatrix = {
                {0, 0, 0, 0, 0},
                {0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0},
                {0, 0, 0, 1, 0},
                {0, 0, 0, 0, 0}
        };

        System.out.println(bomb(testMatrix));
    }


    public static int bomb(int[][] A){
        int n=A.length;
        int m=A[0].length;
        Queue<int[]> queue=new LinkedList<>();
        int[][]dist=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(A[i][j]==1){
                    queue.add(new int[]{i,j});
                    dist[i][j]=0;
                }else{
                    dist[i][j]=-1;
                }
            }
        }
        int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int minDist=Integer.MIN_VALUE;
        while(!queue.isEmpty()){
            int[] current=queue.poll();
            int r=current[0];
            int c=current[1];

            for(int[] dir : directions){
                int nr=r+dir[0];
                int nc=c+dir[1];

                if(nr>=0 && nr<n && nc>=0 && nc<m && dist[nr][nc]==-1){
                    dist[nr][nc]=dist[r][c]+1;
                    minDist=Math.max(dist[nr][nc],minDist);
                    queue.add(new int[]{nr,nc});
                }
            }

        }
        System.out.println(Arrays.deepToString(dist));
        return minDist;
    }

    public static int solve(int[] value, int[] weight, int capacity) {
        int[] dp=new int[capacity+1];
        for(int i=0;i<value.length;i++){
            for(int j=capacity;j>=weight[i];j--){
                dp[j]=Math.max(dp[j],value[i]+dp[j-weight[i]]);
            }
        }
        return dp[capacity];
    }


    public static int solve(int digit, int sum) {
        int MOD=1000000007;
        int[][] dp=new int[digit+1][sum+1];

        // Fill the first row
        for(int d=1;d<=9;d++){
            if(d<=sum){
                dp[1][d]=1;
            }
        }

        for(int i=2;i<=digit;i++){
            for(int j=1;j<=sum;j++){
                for(int d=0;d<=9;d++){
                    if(j-d>=0){
                        dp[i][j]=(dp[i][j]+dp[i-1][j-d])%MOD;
                    }
                }
            }
        }
        return dp[digit][sum];
    }

    public static int countMinSquares(int A) {
        int[] dp=new int[A+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        for(int i=1;i<=A;i++){
            for(int j=1;j*j<=i;j++){
                int square=j*j;
                dp[i]=Math.min(dp[i],1+dp[i-square]);
            }
        }
        return dp[A];
    }

    public static int solve(int[] prices) {
        int n=prices.length;
        int[] dp=new int[n+1];
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=i;j++) {
                dp[i]=Math.max(dp[i], prices[j-1]+dp[i-j]);
            }
        }
        return dp[n];
    }
}

