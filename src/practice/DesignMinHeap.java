package practice;

import java.util.ArrayList;

public class DesignMinHeap {
    private final ArrayList<Integer> minHeap;

    DesignMinHeap(){
        minHeap=new ArrayList<>();
    }

    DesignMinHeap(int[] A){
        minHeap=new ArrayList<>();
        for(int a : A){
            minHeap.add(a);
        }
        int n=minHeap.size();
        int firstNonLeafIndex=(n/2)-1;
        for(int i=firstNonLeafIndex;i>=0;i--){
            downHeapify(i);
        }
    }

    private void downHeapify(int pi){
        while(true){
            int minIndex=pi;
            int leftChildIndex=pi*2+1;
            int rightChildIndex=pi*2+2;
            if(leftChildIndex<minHeap.size() && minHeap.get(leftChildIndex)<minHeap.get(minIndex)){
                minIndex=leftChildIndex;
            }
            if(rightChildIndex<minHeap.size() && minHeap.get(rightChildIndex)<minHeap.get(minIndex)){
                minIndex=rightChildIndex;
            }
            if(minIndex==pi){
                break;
            }
            swap(minIndex,pi);
            pi=minIndex;
        }
    }

    private void swap(int i, int j){
        int temp=minHeap.get(i);
        minHeap.set(i, minHeap.get(j));
        minHeap.set(j,temp);
    }

    public void insert(int value){
        minHeap.add(value);
        upHeapify(minHeap.size()-1);
    }

    private void upHeapify(int index){
        while(index>0){
            int pi=(index-1)/2;
            if(minHeap.get(pi)>minHeap.get(index)){
                swap(pi,index);
                index=pi;
            }else{
                break;
            }
        }
    }

    public int remove(){
        if(minHeap.isEmpty())return -1;
        int removed=minHeap.getFirst();
        swap(0,minHeap.size()-1);
        minHeap.removeLast();
        if(!minHeap.isEmpty()){
            downHeapify(0);
        }
        return removed;
    }

    public int peek(){
        return minHeap.isEmpty()?-1:minHeap.getFirst();
    }

    static void main() {
        int[] A={7,6,5,4,3,2};
        DesignMinHeap minHeap=new DesignMinHeap(A);
        System.out.println(minHeap.minHeap);
    }
}
