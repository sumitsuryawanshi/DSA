package DSA4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class MinHeap2 {
    static void main(String[] args) {
//        int[] A={3,2,1,5,6,4};
//        heapSort(A);
//        System.out.println(findKthLargest(A,2));

//        int B = 4;
//        int[] A = {1, 2, 3, 4, 5, 6};
//         [-1, -1, -1, 1, 2, 3]
//        System.out.println(Arrays.toString(BthLargetsElement(A,B)));

//        int[] A={1, 2, 3, 4, 5};
//        ans =[-1, -1, 6, 24, 60]
//        System.out.println(Arrays.toString(largets3EleProduct(A)));

//        int[][] A = {
//                {5, 9, 11},
//                {9, 11, 13},
//                {10, 12, 15},
//                {13, 14, 16},
//                {16, 20, 21}
//        };
//
//        int B=12;
//        System.out.println(kthSmallestInSortedMatrix(A,B));

        int[] A={1, 2, 5, 4, 3};
        System.out.println(Arrays.toString(runningMedian(A)));
    }

    public static int[] runningMedian(int[] A){
        PriorityQueue<Integer> max=new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> min=new PriorityQueue<>();
        ArrayList<Integer> result=new ArrayList<>();

        for(int i=0;i<A.length;i++){

            if(max.isEmpty()){
                max.add(A[i]);
            }else if(max.peek()>A[i]){
                max.add(A[i]);
            }else{
                min.add(A[i]);
            }

            if(max.size()>min.size()+1){
                min.add(max.poll());
            }else if(min.size()>max.size()){
                max.add(min.poll());
            }

            result.add(max.peek());
        }
        return result.stream().mapToInt(i->i).toArray();
    }

    public static int kthSmallestInSortedMatrix(int[][] A, int k){
        int n=A.length;
        int m=A[0].length;
        PriorityQueue<int[]> minHeap=new PriorityQueue<int[]>((a,b)->a[0]-b[0]);
        for(int i=0;i<n;i++) {
            minHeap.add(new int[] {A[i][0],i,0});
        }
        int kthSmallest=-1;
        for(int i=0;i<k;i++) {
            int[] current=minHeap.poll();

            kthSmallest=current[0];
            int row=current[1], col=current[2];

            if(col+1<m) {
                minHeap.add(new int[] {A[row][col+1],row,col+1});
            }
        }
        return kthSmallest;
    }

    public static int[] largets3EleProduct(int[] A){
        int n=A.length;
        ArrayList<Integer> result=new ArrayList<>();
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0;i<n;i++){
            pq.add(A[i]);
            if(pq.size()>3){
                pq.poll();
            }
            if(pq.size()<3){
                result.add(-1);
            }else{
                ArrayList<Integer> list=new ArrayList<>(pq);
                int product=list.get(0)*list.get(1)*list.get(2);
                result.add(product);
            }
        }
        return result.stream().mapToInt(i->i).toArray();
    }

    public static int[] BthLargetsElement(int[]A, int B){
        ArrayList<Integer> result=new ArrayList<>();
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0;i<A.length;i++){
            pq.add(A[i]);
            if(pq.size()>B){
                pq.poll();
            }
            if(pq.size()<B){
                result.add(-1);
            }else{
                result.add(pq.peek());
            }
        }
        return result.stream().mapToInt(i->i).toArray();
    }

    public static int findKthLargest(int [] A, int k){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i=0;i<k;i++){
            pq.add(A[i]);
        }
        for(int i=k;i<A.length;i++){
            if(!pq.isEmpty() && pq.peek()<A[i]){
                pq.poll();
                pq.add(A[i]);
            }
        }
//        System.out.println(pq);
        return pq.peek();

    }

    public static void heapSort(int[] A){
        System.out.println(Arrays.toString(A));
        int n=A.length;
        int nonLeafIndex=n/2-1;
        for(int i=nonLeafIndex;i>=0;i--){
            downHeapify(A,i,n);
        }
        System.out.println(Arrays.toString(A));
        for(int i=n-1;i>0;i--){
            swap(0,i,A);
            downHeapify(A,0,i);
        }
        System.out.println(Arrays.toString(A));
    }

    private static void downHeapify(int[] A, int pi, int size){
        while(true){
            int maxIndex=pi;
            int li=2*pi+1;
            int ri=2*pi+2;
            if(li<size && A[li]>A[maxIndex]){
                maxIndex=li;
            }
            if(ri<size && A[ri]> A[maxIndex]){
                maxIndex=ri;
            }
            if(maxIndex==pi){
                break;
            }
            swap(pi, maxIndex, A);
            pi=maxIndex;
        }
    }
    private static void swap(int pi, int maxIndex, int[] A){
        int temp=A[pi];
        A[pi]=A[maxIndex];
        A[maxIndex]=temp;
    }


}
