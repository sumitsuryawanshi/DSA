package DSA4;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class Greedy {
    static void main() {
        int[] A = {1, 3, 2, 3, 3}; //expiry
        int[] B = {5, 6, 1, 3, 9}; //profit

        System.out.println(flipkart(A,B));
    }

    static class Pair{
        int expiry, profit;
        public Pair(int expiry, int profit){
            this.expiry=expiry;
            this.profit=profit;
        }
    }

    private static int flipkart(int[] A,int[] B){
        int MOD=1000000007;
        int n=A.length;
        Pair[] pair=pairSort(A,B);
        int maxProfit=0;
        PriorityQueue<Pair> priorityQueue=new PriorityQueue<>(Comparator.comparingInt(e->e.profit));
        int time=0;

        for(int i=0;i<n;i++){
            int expiryTime=pair[i].expiry;
            if(time<expiryTime){
                priorityQueue.add(pair[i]);
                time++;
            }else if(!priorityQueue.isEmpty() && pair[i].profit>priorityQueue.peek().profit){
                priorityQueue.poll();
                priorityQueue.add(pair[i]);
            }
        }
        while(!priorityQueue.isEmpty()){
            maxProfit=(maxProfit+priorityQueue.poll().profit)%MOD;
        }
        return maxProfit;
    }

    private static Pair[] pairSort(int[] A, int[] B){
        int n=A.length;
        Pair[] pair=new Pair[n];
        for(int i=0;i<n;i++){
            pair[i]=new Pair(A[i],B[i]);
        }
        Arrays.sort(pair, Comparator.comparingInt(e->e.expiry));
        return pair;
    }


}
