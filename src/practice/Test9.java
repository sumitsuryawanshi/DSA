package practice;

import java.util.Arrays;

public class Test9 {
    static void main() {
//        int A=5;
//        System.out.println(climbStairs(A));
        int A=6;
        System.out.println(countMinSquares1(A));
    }



    public static int countMinSquares1(int A){
        int[] dp=new int[A+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        for(int i=1;i<=A;i++){
            for(int j=1;j*j<=i;j++){
                int square=j*j;
                dp[i]= Math.min(dp[i],1+dp[i-square]);
            }
        }
        return dp[A];
    }

    public static int countMinSquares(int A){
        int[] dp=new int[A+1];
        Arrays.fill(dp,-1);
        return findMinSquare(A, dp);
    }

    private static int findMinSquare(int A, int[] dp) {
        if(A==0){
            return 0;
        }
        if(dp[A]!=-1){
            return dp[A];
        }
        int minCount=Integer.MAX_VALUE;
        for(int i=1;i*i<=A;i++){
            int square=i*i;
            int currentCount=1+findMinSquare(A-square, dp);
            minCount=Math.min(minCount,currentCount);
        }
        return dp[A]=minCount;
    }


    public static int climbStairs(int A) {
        int[] dp=new int[A+1];
        Arrays.fill(dp,-1);
        return climb(A);
    }

    public static int climb(int A){
        if(A==1 || A==2){
            return A;
        }
        int MOD=1000000007;
        return (climb(A-1)+climb(A-2))%MOD;
    }
}
