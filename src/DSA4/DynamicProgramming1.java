package DSA4;

import javax.swing.tree.TreeNode;
import java.util.ArrayList;
import java.util.Arrays;

public class DynamicProgramming1 {
    static void main(String[] args) {
//        int A=6;
//        System.out.println(fib(A));
//        int[] dp=new int[A+1];
//        Arrays.fill(dp,-1);
//        System.out.println(fib1(A,dp));


//        int A=3;
//        int[] dp=new int[A+1];
//        Arrays.fill(dp,-1);
//        System.out.println(climbStair(A, dp));
//        System.out.println(climbStair1(A));

//        int A=5;
//        int[] dp=new int[A+1];
//        Arrays.fill(dp,-1);
//        System.out.println(countPerfectSquare(A,dp));
//        System.out.println(countPerfectSquare1(A));

//        int[] A={2, 3, -2, 0, -4, -2};
//        System.out.println(maxProduct(A));

        TreeNode root=new TreeNode(10);



        // Level 1
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        // Level 2 (children of 20)
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);

        // Level 2 (children of 30)
        root.right.right = new TreeNode(60);

        // Level 3 (children of 50)
        root.left.right.left = new TreeNode(70);
        root.left.right.right = new TreeNode(80);

        // Level 3 (children of 60)
        root.right.right.left = new TreeNode(90);

//        40, 20, 70, 50, 80, 10, 30, 90, 60

        System.out.println(morris(root));
    }

    static class TreeNode{
        int val;
        TreeNode right, left;
        TreeNode(int val){
            this.val=val;
            this.right=this.left=null;
        }
    }

    public static ArrayList<Integer> morris(TreeNode root){
        ArrayList<Integer> result=new ArrayList<>();
        TreeNode current=root;
        while(current!=null){
            if(current.left!=null){
                TreeNode rightMost=rightMost(current.left,current);
                if(rightMost.right==null){
                    rightMost.right=current;
                    current=current.left;
                }else{
                    result.add(current.val);
                    rightMost.right=null;
                    current=current.right;
                }
            }else{
                result.add(current.val);
                current=current.right;
            }
        }

        return result;
    }

    private static  TreeNode rightMost(TreeNode current, TreeNode c1) {
        TreeNode temp=current;
        while(temp.right!=null && temp.right!=c1){
            temp=temp.right;
        }
        return temp;
    }


    public static int maxProduct(int[] A){
        int maxProduct=A[0];
        int minProduct=A[0];
        int result=A[0];
        for(int i=1;i<A.length;i++){
            int a=A[i];
            if(a<0){
                int temp=maxProduct;
                maxProduct=minProduct;
                minProduct=temp;
            }
            maxProduct=Math.max(a,maxProduct*a);
            minProduct=Math.min(a,minProduct*a);
            result=Math.max(result,maxProduct);
        }
        return result;
    }

    public static int countPerfectSquare1(int A){
        int[] dp=new int[A+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        for(int i=1;i<=A;i++){
            for(int j=1;j*j<=i;j++){
                int square=j*j;
                dp[i]=Math.min(dp[i],dp[i-square]+1);
            }
        }
        return dp[A];
    }

    public static int countPerfectSquare(int A, int[] dp){
//        zero require zero square
        if(A==0){
            return dp[A]=A;
        }
        if(dp[A]!=-1){
            return dp[A];
        }
        int min=Integer.MAX_VALUE;
        for(int i=1;i*i<=A;i++){
            int rRes=countPerfectSquare(A-i*i,dp);
            min=Math.min(min,rRes);
        }
        return dp[A]=min+1;
    }



    public static int climbStair1(int A){
        int MOD=1000000007;
        if(A==1 || A==2){
            return A;
        }
        int prev1=1, prev2=2;
        for(int i=3;i<=A;i++){
            int current=(prev1+prev2)%MOD;
            prev1=prev2;
            prev2=current;
        }
        return prev2;
    }

    public static int climbStair(int A, int[] dp){
        if(A==1 || A==2){
            return A;
        }
        if(dp[A]!=-1){
            return dp[A];
        }
        return dp[A]=climbStair(A-1,dp)+climbStair(A-2,dp);
    }




    public static int fib1(int A, int[] dp){
        if(A==0|| A==1){
            return A;
        }
        if(dp[A]!=-1){
            return dp[A];
        }
        return dp[A]=fib1(A-1,dp)+fib1(A-2,dp);
    }

    public static int fib(int A){
        int prev1=0;
        int prev2=1;
        for(int i=2;i<=A;i++){
            int current=prev1+prev2;
            prev1=prev2;
            prev2=current;
        }
        return prev2;
    }
}
