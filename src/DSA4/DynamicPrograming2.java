package DSA4;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class DynamicPrograming2 {
    static void main(String[] args) {
//        int[] A={2,7,9,3,1};
//        System.out.println(houseRobber(A));
//        System.out.println(houseRobber1(A));

//        int[][] A = {
//                {0, 0, 0},
//                {0, 1, 0},
//                {0, 0, 0}
//        };
//        System.out.println(uniquePathsWithObstacles(A));
//        System.out.println(uniquePathsWithObstacles1(A));
//        System.out.println(uniquePathsWithObstacles2(A));
//        System.out.println(uniquePathsWithObstacles3(A));

//        int digit=4;
//        int sum=10;
//        System.out.println(ndigitNumber(digit,sum));

        int[][]A= {
        {1, 3, 2},
        {4, 3, 1},
        {5, 6, 1},
        };
        System.out.println(minPathSum(A));
    }

    public static int minPathSum(int[][] A){
        int n=A.length;
        int m=A[0].length;
        int[][]dp=new int[n][m];

        dp[0][0]=A[0][0];

        for(int j=1;j<n;j++){
            dp[0][j]=dp[0][j-1]+A[0][j];
        }

        for(int i=1;i<n;i++){
            dp[i][0]=dp[i-1][0]+A[i][0];
        }

        for(int i=1;i<m;i++){
            for(int j=1;j<m;j++){
                dp[i][j]=A[i][j]+Math.min(dp[i-1][j],dp[i][j-1]);
            }
        }
        return dp[n-1][m-1];
    }

    public static int ndigitNumber(int digit, int sum){
        int MOD=1000000007;
        int[][]dp=new int[digit+1][sum+1];
        for(int d=1;d<=9;d++){
            if(d<=sum){
                dp[1][d]=1;
            }
        }
        for(int i=2;i<=digit;i++){
            for(int j=1;j<=sum;j++){
                for(int d=0;d<=9;d++){
                    if(j-d>0){
                        dp[i][j]=(dp[i][j]+dp[i-1][j-d])%MOD;
                    }else{
                        break;
                    }
                }
            }
        }
        System.out.println(Arrays.deepToString(dp));
        return dp[digit][sum];
    }

    public static int uniquePathsWithObstacles3(int[][] A){
        int n=A.length;
        int m=A[0].length;
        int[][]dp=new int[n][m];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        return solve(A,n-1,m-1,dp);
    }

    private static int solve(int[][] A, int r, int c, int[][]dp) {
        if(r<0 || c<0 || A[r][c]==1){
            return 0;
        }
        if(r==0 && c==0){
            return 1;
        }
        if(dp[r][c]!=-1){
            return dp[r][c];
        }
        int path1=solve(A,r-1,c,dp);
        int path2=solve(A,r,c-1,dp);
        return dp[r][c]=path1+path2;
    }


    public static int uniquePathsWithObstacles2(int[][] A){
        int n=A.length;
        int m=A[0].length;
        if(A[0][0]==1 || A[n-1][m-1]==1){
            return 0;
        }
        int[][] dp=new int[n][m];
        dp[0][0]=1;
//        Fill the first col
        for(int i=1;i<n;i++){
            dp[i][0]=(A[i][0]==0 && dp[i-1][0]==1)?1:0;
        }
//        Fill the first row
        for(int j=1;j<m;j++){
            dp[0][j]=(A[0][j]==0 && dp[0][j-1]==1)?1:0;
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(A[i][j]==1){
                    dp[i][j]=0;
                }else{
                    dp[i][j]=dp[i-1][j]+dp[i][j-1];
                }
            }
        }
        return dp[n-1][m-1];
    }

//    Using DP
    public static int uniquePathsWithObstacles1(int[][] A){
        int n=A.length;
        int m=A[0].length;
        if(A[0][0]==1 || A[n-1][m-1]==1){
            return 0;
        }
        int[] dp=new int[m];
        dp[0]=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(A[i][j]==1){
                    dp[j]=0;
                }else if(j>0){
                    dp[j]+=dp[j-1];
                }

            }
        }
        return dp[m-1];
    }

//Using BSF
    public static int uniquePathsWithObstacles(int[][] A){
        int[][] directions={{0,1},{1,0}};
        int n=A.length;
        int m=A[0].length;
        if(A[0][0]==1 || A[n-1][m-1]==1){
            return 0;
        }
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{0,0});
        int pathCOunt=0;
        while(!q.isEmpty()){
            int[] current=q.poll();
            int r=current[0];
            int c=current[1];
            if(r==n-1 && c==m-1){
                pathCOunt++;
                continue;
            }
            for(int[] direction : directions){
                int nr=r+direction[0];
                int nc=c+direction[1];
                if(nr>=0 && nr<n && nc>=0 && nc<m && A[nr][nc]==0){
                    q.add(new int[]{nr,nc});
                }
            }
        }
        return pathCOunt;
    }

    public static int houseRobber(int[] A){
        int n=A.length;
        if(n==1){
            return A[0];
        }
        int[] dp=new int[n+1];
        dp[0]=A[0];
        dp[1]=Math.max(dp[0],A[1]);
        for(int i=2;i<n;i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + A[i]);
        }
        return dp[n-1];
    }

    public static int houseRobber1(int[] A){
        int n=A.length;
        if(n==1){
            return A[0];
        }
        int prev2=A[0];
        int prev1=Math.max(prev2,A[1]);
        for(int i=2;i<n;i++){
            int current=Math.max(prev1,prev2+A[i]);
            prev2=prev1;
            prev1=current;
        }
        return prev1;
    }


}
