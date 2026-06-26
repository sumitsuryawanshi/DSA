package DSA4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

public class MaxHeap {
    ArrayList<Integer> maxHeap;

    public MaxHeap(){
        maxHeap=new ArrayList<>();
    }

    public MaxHeap(int[] A){
        maxHeap=new ArrayList<>();
        for(int a : A){
            maxHeap.add(a);
        }
        int n=maxHeap.size();
        int nonLeafIndex=n/2 -1;
        for(int i=nonLeafIndex;i>=0;i--){
            downHeapify(i);
        }
    }

    public void downHeapify(int pi){
        while(true){
            int maxIndex=pi;
            int li=2*pi+1;
            int ri=2*pi+2;
            if(li<maxHeap.size() && maxHeap.get(li)>maxHeap.get(maxIndex)){
                maxIndex=li;
            }
            if(ri<maxHeap.size() && maxHeap.get(ri)>maxHeap.get(maxIndex)){
                maxIndex=ri;
            }
            if(maxIndex==pi){
                break;
            }
            swap(pi,maxIndex);
            pi=maxIndex;
        }
    }

    public void swap(int pi, int maxIndex){
        int temp=maxHeap.get(pi);
        maxHeap.set(pi,maxHeap.get(maxIndex));
        maxHeap.set(maxIndex,temp);
    }

    public void add(int el){
        maxHeap.add(el);
        upHeapify(maxHeap.size()-1);
    }

    private void upHeapify(int i){
        while(i>0){
            int pi=(i-1)/2;
            if(maxHeap.get(pi)<maxHeap.get(i)){
                swap(i,pi);
                i=pi;
            }else{
                break;
            }
        }
    }

    public int remove(int index){
        int remove=maxHeap.get(index);
        swap(index, maxHeap.size()-1);
        maxHeap.remove(maxHeap.size()-1);
        if (index < maxHeap.size()) {
            downHeapify(index);
        }
        return remove;
    }

    public int peek(){
        if(maxHeap==null){
            return -1;
        }
        return maxHeap.get(0);
    }

    public int size(){
        return maxHeap.size();
    }

    public boolean isEmpty(){
        return maxHeap.isEmpty();
    }

    public void printMaxHeap(){
        System.out.println(maxHeap);
    }


    static void main(String[] args) {
        int[] A={5, 13, 12, 20, 34, 24, 22, 35, 25};
        MaxHeap maxHeap=new MaxHeap(A);
        maxHeap.printMaxHeap();
        ArrayList<Integer> list=new ArrayList<>();
        for(int a : A) {
            list.add(a);
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        pq.addAll(list);
        System.out.println(pq);
    }
}
