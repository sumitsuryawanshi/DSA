package practice;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

public class Test8 {

    static class Node {
        int originalValue;
        int nextValue;

        public Node(int originalValue, int nextValue) {
            this.originalValue = originalValue;
            this.nextValue = nextValue;
        }
    }

    static class Pair{
        int expiry;
        int profit;
        public Pair(int expiry, int profit){
            this.expiry=expiry;
            this.profit=profit;
        }
    }

    static void main() {
//        int[] A={5, 1, 4, 2};
//        int B=5;
//        System.out.println(solve(A,B));

//        int A = 2;
//        int[] B = {15, 20, 99, 1};//-1 15 20 1
//        System.out.println(Arrays.toString(solve(A,B)));

//        int[][] B = {
//                {0, 30},
//                {5, 10},
//                {15, 20}
//        };
//        System.out.println(meetingRooms(B));
//        int[] A={4,7,9};
//        int B=0;
//        System.out.println(Arrays.toString(solve1(A,B)));

//        int[] A = {1, 2, 5, 4, 3};
//        System.out.println(Arrays.toString(runningMedian(A)));

        int[] A = {1, 3, 2, 3, 3};
        int[] B = {5, 6, 1, 3, 9};
        System.out.println(solve2(A,B));
    }

    public static int solve2(int[] expiry, int[] profit){
        int n=expiry.length;
        int maxProfit=0;
        int MOD=1000000007;
        Pair[] pairs=new Pair[n];
        for(int i=0;i<n;i++){
            pairs[i]=new Pair(expiry[i],profit[i]);
        }

        Arrays.sort(pairs, Comparator.comparingInt(i->i.expiry));
        System.out.println(Arrays.toString(pairs));
        PriorityQueue<Pair> priorityQueue=new PriorityQueue<>(Comparator.comparingInt(i->i.profit));
        int time=0;

        for(int i=0;i<n;i++){
            if(time<pairs[i].expiry){
                priorityQueue.add(pairs[i]);
                time++;
            } else if (!priorityQueue.isEmpty() && pairs[i].profit>priorityQueue.peek().profit) {
                priorityQueue.poll();
                priorityQueue.add(pairs[i]);
            }
        }
        while(!priorityQueue.isEmpty()){
            maxProfit=(maxProfit+priorityQueue.poll().profit)%MOD;
        }

        return maxProfit;
    }

    private static int[] runningMedian(int[] A) {
        int n = A.length;
        int[] result = new int[n];
        PriorityQueue<Integer> leftMax = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> rightMin = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            int number = A[i];
            if (leftMax.isEmpty() || leftMax.peek() >= number) {
                leftMax.add(number);
            } else {
                rightMin.add(number);
            }

            if (leftMax.size() > rightMin.size() + 1) {
                rightMin.add(leftMax.poll());
            } else if (rightMin.size() > leftMax.size()) {
                leftMax.add(rightMin.poll());
            }
            if (!leftMax.isEmpty()) {
                result[i] = leftMax.peek();
            }
        }
        return result;
    }

    public static int[] solve1(int[] A, int B) {
        int n = A.length;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[] result = new int[n];
        int index = 0;
//        put first B elements in priority queue.
        for (int i = 0; i <= B; i++) {
            pq.add(A[i]);
        }
        for (int i = B + 1; i < n; i++) {
            result[index++] = pq.poll();
            pq.add(A[i]);
        }

        while (!pq.isEmpty()) {
            result[index++] = pq.poll();
        }
        return result;
    }

    public static int meetingRooms(int[][] B) {
        Arrays.sort(B, (a, b) -> a[1] - b[1]);
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(B[0][1]);
        for (int i = 1; i < B.length; i++) {
            if (B[i][0] >= pq.peek()) {
                pq.poll();
            }
            pq.add(B[i][1]);
        }
        return pq.size();
    }

    public static int[] solve(int A, int[] B) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[] result = new int[B.length];
        for (int i = 0; i < B.length; i++) {
            pq.add(B[i]);
            if (pq.size() > A) {
                pq.poll();
            }
            result[i] = pq.size() < A ? -1 : pq.peek();
        }
        return result;
    }

    public static int solve(int[] A, int B) {
//        Sort based on next value if next value are not same otherwise sort based on original value.
        PriorityQueue<Node> min = new PriorityQueue<>((a, b) -> {
            if (a.nextValue != b.nextValue) {
                return a.nextValue - b.nextValue;
            }
            return a.originalValue - b.originalValue;
        });

        int ans = Integer.MIN_VALUE;

        for (int a : A) {
            ans = Math.max(a, ans);
            min.add(new Node(a, a + a));
        }

        for (int i = 0; i < B; i++) {
            Node best = min.poll();
            assert best != null;
            ans = Math.max(ans, best.nextValue);
            best.nextValue += best.originalValue;
            min.add(best);
        }

        return ans;
    }

}
