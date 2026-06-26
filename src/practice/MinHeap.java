package practice;

import java.util.ArrayList;
import java.util.Arrays;

public class MinHeap<T extends Comparable<T>> {

    private final ArrayList<T> minHeap;

    public MinHeap(){
        minHeap=new ArrayList<>();
    }

    public MinHeap(T[] A){
        minHeap=new ArrayList<>();
        minHeap.addAll(Arrays.asList(A));
        int n=minHeap.size();
        int firstNonLeafNode=(n/2)-1;
        for(int i=firstNonLeafNode;i>=0;i--){
            downHeapify(i);
        }
    }

    private void downHeapify(int pi){
        while(true){
            int minIndex=pi;
            int leftChildIndex=pi*2+1;
            int rightChildIndex=pi*2+2;
            if(leftChildIndex<minHeap.size() && minHeap.get(leftChildIndex).compareTo(minHeap.get(minIndex))<0){
                minIndex=leftChildIndex;
            }
            if(rightChildIndex<minHeap.size() && minHeap.get(rightChildIndex).compareTo(minHeap.get(minIndex))<0){
                minIndex=rightChildIndex;
            }

            if(minIndex==pi){
                break;
            }
            swap(minIndex,pi);
            pi=minIndex;
        }
    }

    private void swap(int minIndex, int pi){
        T temp=minHeap.get(minIndex);
        minHeap.set(minIndex,minHeap.get(pi));
        minHeap.set(pi,temp);
    }

    public void insert(T value){
        minHeap.add(value);
        upHeapify(minHeap.size()-1);
    }

    private void upHeapify(int index){
        while(index>0){
            int pi=(index-1)/2;
            if(minHeap.get(pi).compareTo(minHeap.get(index))>0){
                swap(index,pi);
                index=pi;
            }else{
                break;
            }
        }
    }

    public T remove(){
        if(isEmpty())return null;
        T removed=minHeap.getFirst();
        swap(0,minHeap.size()-1);
        minHeap.removeLast();
        if(!isEmpty()){
            downHeapify(0);
        }
        return removed;
    }

    public T peek(){
        return !minHeap.isEmpty()?minHeap.getFirst():null;
    }

    public int size(){
        return minHeap.size();
    }

    public boolean isEmpty(){
        return minHeap.isEmpty();
    }

    static void main() {

        Integer[] A={7,6,5,4,3,2};
        MinHeap<Integer> minHeap=new MinHeap<>(A);
        System.out.println(Arrays.toString(minHeap.minHeap.toArray()));
        minHeap.insert(1);
        System.out.println(Arrays.toString(minHeap.minHeap.toArray()));
        System.out.println(minHeap.remove());
        System.out.println(Arrays.toString(minHeap.minHeap.toArray()));
        System.out.println(minHeap.peek());
        System.out.println(minHeap.size());
    }
}
