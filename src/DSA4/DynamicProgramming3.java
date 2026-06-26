package DSA4;

import java.util.ArrayList;

public class DynamicProgramming3 {
    static void main(String[] args) {
        int[] A={9,4,7,2,3,5};
        int target=12;
//        int[]A={1,2,3};
//        System.out.println(subset(A));
        System.out.println(subsetSum(A,target));
        System.out.println(subSetSum(A));
    }

    public static boolean subSetSum(int[] A){
        int n=A.length;
        int sum=0;
        for(int a : A){
            sum+=a;
        }
        if(sum%2!=0){
            return false;
        }
        int target=10;
        boolean[][] dp=new boolean[n][target+1];
//        Sum 0 is always possible by taking empty set
        for(int i=0;i<n;i++){
            dp[i][0]=true;
        }
//        for the first row
        if(A[0]<=target){
            dp[0][A[0]]=true;
        }
        for(int i=1;i<n;i++){
            for(int j=1;j<=target;j++){
//                choice 1: skip the element
                dp[i][j]=dp[i-1][j];
//                choice 2: include the current element.
                if(A[i]<=j){
                    dp[i][j]=dp[i][j]||dp[i-1][j-A[i]];
                }
            }
        }
        return dp[n-1][target];
    }
    static Boolean[][] dp;
    public static boolean subsetSum(int[]A, int target){
        int n=A.length;
        dp=new Boolean[n+1][target+1];
        return findSubsetSum(A, A.length-1,target);
    }

    public static boolean findSubsetSum(int[] A, int index, int sum){
        if(sum==0){
            return true;
        }
        if(index < 0 || sum<0){
            return false;
        }
        if(dp[index][sum]!=null){
            return dp[index][sum];
        }
        boolean a=findSubsetSum(A,index-1,sum);
        boolean b=findSubsetSum(A,index-1,sum-A[index]);
        dp[index][sum]=a||b;
        return dp[index][sum];
    }


    public static ArrayList<ArrayList<Integer>> subset(int[] A){
        ArrayList<ArrayList<Integer>> result=new ArrayList<>();
        generateSubset(A, 0, new ArrayList<Integer>(), result);
        return result;
    }

    public static void generateSubset(int[] A, int index, ArrayList<Integer> current, ArrayList<ArrayList<Integer>> result){
        if(index==A.length){
            result.add(new ArrayList<>(current));
            return;
        }
        generateSubset(A, index+1, current,result);

        current.add(A[index]);
        generateSubset(A,index+1, current, result);
        current.remove(current.size()-1);
    }

}
