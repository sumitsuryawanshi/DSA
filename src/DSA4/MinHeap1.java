package DSA4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

public class MinHeap1 {
    static void main(String[] args) {
        int[] A={5,12,20,25,13,24,22,35,34};
        List<Integer> heap=Arrays.stream(A).boxed().collect(Collectors.toList());
        System.out.println(heap);
        insert(heap,10);
        System.out.println(heap);
        remove(heap,0);
        System.out.println(heap);
    }


    public static int[] heapQueries(int[][] A){
        int n=A.length;
        PriorityQueue<Integer> minHeap=new PriorityQueue<>();
        ArrayList<Integer> result=new ArrayList<>();
        for(int i=0;i<n;i++){
            int P=A[i][0];
            int Q=A[i][1];
            if(P==1 && Q==-1){
                if(!minHeap.isEmpty()){
                    result.add(minHeap.remove());
                }else{
                    result.add(-1);
                }
            }
            if(P==2){
                minHeap.add(Q);
            }
        }
        return result.stream().mapToInt(i->i).toArray();
    }

    public static void insert(List<Integer> heap, int element){
        heap.add(element);

        upHeapify(heap);
    }

    public static void upHeapify(List<Integer> heap){
        int i=heap.size()-1;
        while(i>0){
            int pi=(i-1)/2;
            if(heap.get(pi)>heap.get(i)){
                swap(pi,i,heap);
                i=pi;
            }else{
                break;
            }
        }
    }

    public static void swap(int pi, int i, List<Integer> heap){
        int temp=heap.get(i);
        heap.set(i,heap.get(pi));
        heap.set(pi,temp);
    }


    public static void remove(List<Integer> heap, int index){
        swap(index, heap.size()-1, heap);
        heap.remove(heap.size()-1);
//        downHeapify(heap,index);
        downHeapify1(heap,index);
    }


    public static void downHeapify1(List<Integer> heap, int pi){
        while(true){
            int minIndex=pi;
            int li=2*pi+1; // Left Child index.
            int ri=2*pi+2; // Right child index.
            if(li<heap.size() && heap.get(li)<heap.get(minIndex)){
                minIndex=li;
            }
            if(ri<heap.size() && heap.get(ri)<heap.get(minIndex)){
                minIndex=ri;
            }
            if(minIndex==pi){
                break;
            }
            swap(pi,minIndex,heap);
            pi=minIndex;
        }
    }


}
