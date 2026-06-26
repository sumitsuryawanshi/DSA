package practice2;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class Test1 {
    static void main() {
//        String [] A = {"abab", "ab", "abcd"};
//        System.out.println(solve(A));

//        int[][] intervals = {
//                {1, 3},
//                {2, 6},
//                {8, 10},
//                {15, 18}
//        };
//
//        ArrayList<ArrayList<Integer>> lists=new ArrayList<>();
//        for(int[] A : intervals){
//            ArrayList<Integer> l=new ArrayList<>();
//            for(int a : A){
//                l.add(a);
//            }
//            lists.add(l);
//        }
//        System.out.println(mergeOverlappingIntervals(lists));

//        int[] A={10, 80, 30, 90, 40, 50, 70};
////        System.out.println(partition(A));
//        System.out.println(Arrays.toString(solve(A)));
//        int[]A={2, 3, 4, 5};
//        System.out.println(Arrays.toString(divisorCount(A)));
        int A=12;
        System.out.println(luckyNumber(A));
    }

    public static int luckyNumber(int A){
        int[] divisors=new int[A+1];
        for(int i=2;i<=A;i++){
            if(divisors[i]==0){
                for(int j=i;j<=A;j+=i){
                    divisors[j]++;
                }
            }
        }
        int count=0;
        for(int i=2;i<=A;i++){
            if(divisors[i]==2){
                count++;
            }
        }
        return count;
    }

    public static int[] divisorCount(int[] A){
        int n=A.length;
        if(n==0){
            return new int[]{};
        }
        int max=Arrays.stream(A).max().getAsInt();

        int[] divisors=new int[max+1];

        for(int i=1;i<=max;i++){
            for(int j=i;j<=max;j+=i){
                divisors[j]++;
            }
        }
        int[] result=new int[n];
        for(int i=0;i<n;i++){
            result[i]=divisors[A[i]];
        }
        return result;
    }

    public static int[] solve(int[] A) {
        quickSort(A,0,A.length-1);
        return A;
    }

    private static void quickSort(int[] A, int start, int end){
        if(start>=end){
            return;
        }
        int partitionIndex=partition(A,start,end);
        quickSort(A,start,partitionIndex-1);
        quickSort(A,partitionIndex+1,end);
    }

    public static int partition(int[] A, int start, int end) {
        int n=A.length;
//        int end=n-1;
        int pivot=A[end];
        int i=start,j=start;
        while(j<end) {
            if(A[j]<pivot) {
                swap(A,i,j);
                i++;
                j++;
            }else {
                j++;
            }
        }
        swap(A,i,j);
        return i;
    }

    private static void swap(int[] A, int i, int j) {
        int temp=A[i];
        A[i]=A[j];
        A[j]=temp;
    }

    public static ArrayList<ArrayList<Integer>> mergeOverlappingIntervals(ArrayList<ArrayList<Integer>> lists){
        ArrayList<ArrayList<Integer>> result=new ArrayList<>();
        ArrayList<Integer> prev=lists.get(0);
        for(int i=1;i<lists.size();i++){
            ArrayList<Integer> current=lists.get(i);
            if(prev.get(1)>=current.get(0)){
//                Overlapped
                prev.set(1,Math.max(prev.get(1),current.get(1)));
            }else{
               result.add(prev);
               prev=current;
            }
        }
        result.add(prev);
        return result;
    }

    public static String solve(String[] A){
        if(A==null || A.length==0){
            return "";
        }
        for(int i=0;i<A[0].length();i++){
            char c=A[0].charAt(i);
            for(int j=1;j<A.length;j++){
                if(i==A[j].length() || A[j].charAt(i)!=c){
                    return A[0].substring(0,i);
                }
            }
        }
        return A[0];
    }
}
