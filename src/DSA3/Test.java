package DSA3;

public class Test {
    static void main(String[] args) {
        int[] A = {1, 2, 3, 4, 3, 5, 6, 2, 1, 7, -4, 1};
        System.out.println(findPivot(A));
    }

    public static int findPivot(int[] A){
        int totalSum=0;
        for(int a : A){
            totalSum+=a;
        }
        System.out.println(totalSum);
        int left=0;
        for(int a : A){
            int right=totalSum-left-a;
            if(left==right){
                return a;
            }
            left+=a;
        }
        return -1;
    }
}
