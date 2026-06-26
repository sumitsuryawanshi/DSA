package practice;

import java.util.ArrayList;
import java.util.Arrays;

public class DynamicProgramming2 {
    static void main() {
        int[][] A = {
                {2},
                {3, 4},
                {6, 5, 7},
                {4, 1, 8, 3}
        };
        ArrayList<ArrayList<Integer>> triangleList = new ArrayList<>();

        for (int[] row : A) {
            ArrayList<Integer> currentRow = new ArrayList<>();
            for (int val : row) {
                currentRow.add(val);
            }
            triangleList.add(currentRow);
        }
        System.out.println(minPathInTriangle(triangleList));
    }

    private static int minPathInTriangle(ArrayList<ArrayList<Integer>> A) {
        int n = A.size();
        int[][] dp = new int[n][n];
//        Last row sum.
        for(int i=0;i<n;i++){
            dp[n-1][i]=A.get(n-1).get(i);
        }
        for(int i=n-2;i>=0;i--){
            for(int j=0;j<=i;j++){
                dp[i][j]=A.get(i).get(j)+Math.min(dp[i+1][j],dp[i+1][j+1]);
            }
        }
        System.out.println(Arrays.deepToString(dp));
        return dp[0][0];
    }
}
