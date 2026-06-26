package practice;

import java.lang.reflect.Array;
import java.util.*;

public class Test2 {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
            left = null;
            right = null;
        }
    }

    static void main(String[] args) {
//        int[] A={2, 1, 5, 6, 2, 3};
//        System.out.println(Arrays.toString(A));
//        System.out.println(Arrays.toString(prevSmaller(A)));
//        System.out.println(Arrays.toString(nextSmaller(A)));
//        System.out.println(largestArea(A));

//        int[] A={1, 3, -1, -3, 5, 3, 6, 7};
//        System.out.println(Arrays.toString(A));
//        int B=3;
//        System.out.println(Arrays.toString(solve3(A,B)));


//        TreeNode root = new TreeNode(15);
//
//        // Level 1
//        root.left = new TreeNode(12);
//        root.right = new TreeNode(20);
//
//        // Level 2 (Children of 12)
//        root.left.left = new TreeNode(10);
//        root.left.right = new TreeNode(14);
//
//        // Level 2 (Children of 20)
//        root.right.left = new TreeNode(16);
//        root.right.right = new TreeNode(27);
//
//        // Level 3 (Child of 10)
//        root.left.left.left = new TreeNode(8);
//
//        delete(root,15);
        int[] A = {0,1,1,1};
        System.out.println(Arrays.toString(A));
        System.out.println(Arrays.toString(solve5(A, 0)));
    }


    static class Pair{
        TreeNode node;
        int index;
        Pair(int index, TreeNode node){
            this.index=index;
            this.node=node;
        }
    }

    private static ArrayList<ArrayList<Integer>> verticalOrderTraversal(TreeNode root){
        LinkedList<Pair> queue=new LinkedList<>();
        TreeMap<Integer,ArrayList<Integer>> map=new TreeMap<>();
        queue.add(new Pair(0,root));

        while(!queue.isEmpty()){
            Pair remove=queue.removeFirst();

            if(map.containsKey(remove.index)){
                map.get(remove.index).add(remove.node.val);
            }else{
                ArrayList<Integer> list=new ArrayList<>();
                list.add(remove.node.val);
                map.put(remove.index, list);
            }

            if(remove.node.left!=null){
                queue.add(new Pair(remove.index-1,remove.node.left));
            }
            if(remove.node.right!=null){
                queue.add(new Pair(remove.index+1,remove.node.right));
            }
        }

        return new ArrayList<ArrayList<Integer>>(map.values());
    }

    private static int[] solve5(int[] A, int B) {
        int n=A.length;
        int left=0, right=0;
        int zeroCount=0;
        int maxLength=0;
        int bestLeft=0;
        while(right<n){

            if(A[right]==0){
                zeroCount++;
            }

            while(zeroCount>B){
                if(A[left++]==0){
                    zeroCount--;
                }
            }

            int currentLength=right-left+1;
            if(currentLength>maxLength){
                maxLength=currentLength;
                bestLeft=left;
            }

            right++;
        }

        int[] result=new int[maxLength];
        for(int i=bestLeft;i<bestLeft+maxLength;i++){
            result[i-bestLeft]=i;
        }

        return result;
    }

    public static int solve4(int[] A, int B) {
        int MOD = 1000000007;
        int n = A.length;
        int left = 0, right = n - 1;
        long count = 0;
        while (left <= right) {
            long sum = A[left] + A[right];

            if (sum == B) {
                if (A[left] == A[right]) {
                    long elements = right - left + 1;
                    count = (count + (elements * (elements - 1) / 2)) % MOD;
                    break;
                } else {
                    int currentLeft = A[left];
                    long leftFreq = 0;
                    while (left <= right && A[left] == currentLeft) {
                        leftFreq++;
                        left++;
                    }

                    int currentRight = A[right];
                    long rightFreq = 0;
                    while (left <= right && A[right] == currentRight) {
                        rightFreq++;
                        right--;
                    }

                    count = (count + (leftFreq * rightFreq)) % MOD;
                }
            } else if (sum < B) {
                left++;
            } else {
                right--;
            }
        }
        return (int) count % MOD;
    }

    private static int[] solve(int[] A, int B) {
        int n = A.length;
        int left = 0, right = 0;
        int sum = 0;
        while (right < n) {
            sum += A[right];
            while (sum > B && left <= right) {
                sum -= A[left++];
            }
            if (sum == B) {
                return Arrays.copyOfRange(A, left, right + 1);
            }
            right++;
        }
        return new int[]{-1};
    }


    private static TreeNode delete(TreeNode root, int key) {
        if (root == null) {
            return root;
        }
        if (root.val == key) {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }

            TreeNode temp = root.left;

            while (temp.right != null) {
                temp = temp.right;
            }

            root.val = temp.val;
            root.left = delete(root.left, temp.val);
        } else if (root.val > key) {
            root.left = delete(root.left, key);
        } else {
            root.right = delete(root.right, key);
        }
        return root;
    }

    private static int[] solve3(int[] A, int B) {
        int n = A.length;
        if (B == 1) {
            return A;
        }
        int[] result = new int[n - B + 1];

        Deque<Integer> deque = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - B) {
                deque.pollFirst();
            }

            while (!deque.isEmpty() && A[deque.peekLast()] < A[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            if (i >= B - 1 && !deque.isEmpty()) {
                result[i - B + 1] = A[deque.peekFirst()];
            }
        }

        return result;
    }

    private static int largestArea(int[] A) {
        int n = A.length;
        int[] leftSmaller = prevSmaller(A);
        int[] rightSmaller = nextSmaller(A);

        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int heigh = A[i];
            int width = rightSmaller[i] - leftSmaller[i] - 1;
            int area = heigh * width;
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }

    private static int[] nextSmaller(int[] A) {
        int n = A.length;
        Stack<Integer> stack = new Stack<>();
        stack.push(n - 1);
        int[] result = new int[n];
        result[n - 1] = n;
        for (int i = n - 2; i >= 0; i--) {
            while (!stack.isEmpty() && A[stack.peek()] >= A[i]) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                result[i] = stack.peek();
            } else {
                result[i] = n;
            }
            stack.push(i);
        }
        return result;
    }

    private static int[] prevSmaller(int[] A) {
        int n = A.length;
        Stack<Integer> stack = new Stack<>();
        stack.push(0);
        int[] result = new int[n];
        result[0] = -1;
        for (int i = 1; i < n; i++) {
            while (!stack.isEmpty() && A[stack.peek()] >= A[i]) {
                stack.pop();
            }
            if (!stack.isEmpty()) {
                result[i] = stack.peek();
            } else {
                result[i] = -1;
            }
            stack.push(i);
        }
        return result;
    }
}
