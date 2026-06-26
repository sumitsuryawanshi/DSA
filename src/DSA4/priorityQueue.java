package DSA4;

import java.util.ArrayList;
import java.util.Arrays;

public class priorityQueue {
    private ArrayList<Integer> heap;

    public priorityQueue(){
        heap=new ArrayList<>();
    }

    public priorityQueue(int[] A){
        heap=new ArrayList<>();
        for(int a: A){
            heap.add(a);
        }
        int n=heap.size();
        int nonLeafIndex=n/2 - 1;
        for(int i=nonLeafIndex;i>=0;i--){
            downHeapify(i);
        }
    }

    private void downHeapify(int pi){
        while(true){
            int minIndex=pi;
            int li=2*pi+1;
            int ri=2*pi+2;
            if(li<heap.size() && heap.get(li)<heap.get(minIndex)){
                minIndex=li;
            }
            if(ri<heap.size() && heap.get(ri)<heap.get(minIndex)){
                minIndex=ri;
            }
            if(minIndex==pi){
                break;
            }
            swap(pi,minIndex);
            pi=minIndex;
        }
    }

    private void swap(int pi, int minIndex){
        int temp=heap.get(pi);
        heap.set(pi,heap.get(minIndex));
        heap.set(minIndex,temp);
    }

    public void add(int el){
        heap.add(el);
        upHeapify();
    }

    private void upHeapify(){
        int i=heap.size()-1;
        while(i>0){
            int pi=(i-1)/2;
            if(heap.get(pi)>heap.get(i)){
                swap(pi,i);
                i=pi;
            }else{
                break;
            }
        }
    }

    public int remove(ArrayList<Integer> heap,int index){
        if(index<0){
            System.out.println("Invalid index");
        }
        int remove=heap.get(index);
        swap(index,heap.size()-1);
        heap.remove(heap.size()-1);
        downHeapify(index);
        return remove;
    }

    public int peek(){
        if(heap==null){
            return -1;
        }
        return heap.get(0);
    }

    public int size(){
        return heap.size();
    }

    public boolean isEmpty(){
        return size()==0;
    }

    public void printHeapArray(){
        System.out.println(heap);
    }

    static void main(String[] args) {
        int[] A={20, 35, 12, 5, 34, 24, 22, 13, 25};
        priorityQueue priorityQueue=new priorityQueue(A);
        priorityQueue.printHeapArray();
    }
}
