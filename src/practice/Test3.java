package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class Test3 {
    static void main() {
//        int[] A = {1, 2, 3, 4};
//        int B = 3;
//        System.out.println(solve(A,B));
//        1 2 3 4 5
//        int[] A={1, 2, 5, 4, 3};
//        System.out.println(Arrays.toString(solve2(A)));
//        System.out.println(Arrays.toString(solve3(A)));

//        int[] A={1, 40, 2, 3};
//        int B=2;
//        System.out.println(Arrays.toString(solve4(A,B)));

//        int[][] A = {{0, 30}, {5, 10}, {15, 20}};
//        System.out.println(solve5(A));
    }

    private static int solve5(int[][] B) {
        Arrays.sort(B,(a,b)->a[0]-b[0]);
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int[] meeting : B){
            int start=meeting[0];
            int end=meeting[1];
            if(!pq.isEmpty() && start>=pq.peek()){
                pq.poll();
            }
            pq.add(end);
        }
        return pq.size();
    }

    public static int[] solve4(int[] A, int B) {
        int n = A.length;
        int index = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[] result = new int[n];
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

    public static int[] solve2(int[] A) {
        PriorityQueue<Integer> leftMax = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> rightMin = new PriorityQueue<>();
        int[] result = new int[A.length];

        for (int i = 0; i < A.length; i++) {
            if (leftMax.isEmpty() || leftMax.peek() >= A[i]) {
                leftMax.add(A[i]);
            } else {
                rightMin.add(A[i]);
            }

            if (leftMax.size() > rightMin.size() + 1) {
                rightMin.add(leftMax.poll());
            } else if (rightMin.size() > leftMax.size()) {
                leftMax.add(rightMin.poll());
            }
//            if (!leftMax.isEmpty()) {
//                result[i]= leftMax.peek();
//            }
            if (!rightMin.isEmpty() && (i + 1) % 2 == 0) {
                result[i] = rightMin.peek();
            } else if (!leftMax.isEmpty()) {
                result[i] = leftMax.peek();
            }
        }
        return result;
    }


    public static int[] solve3(int[] A) {
        PriorityQueue<Integer> leftMax = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> rightMin = new PriorityQueue<>();
        int[] result = new int[A.length];

        for (int i = 0; i < A.length; i++) {
            // 1. Insertion
            if (leftMax.isEmpty() || A[i] <= leftMax.peek()) {
                leftMax.add(A[i]);
            } else {
                rightMin.add(A[i]);
            }

            // 2. Balancing
            if (leftMax.size() > rightMin.size() + 1) {
                rightMin.add(leftMax.poll());
            } else if (rightMin.size() > leftMax.size()) {
                leftMax.add(rightMin.poll());
            }

            // 3. Extraction for "Upper Median"
            // If total count (i+1) is even, sizes will be equal.
            // The upper median is the smallest of the larger half.
            if ((i + 1) % 2 == 0) {
                result[i] = rightMin.peek();
            } else {
                result[i] = leftMax.peek();
            }
        }
        return result;
    }

    static class Element implements Comparable<Element> {
        int currentValue;
        int originalValue;
        int nextValue;

        public Element(int value) {
            this.currentValue = value;
            this.originalValue = value;
            this.nextValue = value + value;
        }

        @Override
        public int compareTo(Element other) {
            // Min-Heap based on what the value WILL become
            return Integer.compare(this.nextValue, other.nextValue);
        }
    }

    public static int solve(int[] A, int B) {
        PriorityQueue<Element> minHeap = new PriorityQueue<>();

        // Initial max in the array before any operations
        int maxValue = 0;
        for (int x : A) {
            maxValue = Math.max(maxValue, x);
            minHeap.add(new Element(x));
        }

        // Perform B operations
        for (int i = 0; i < B; i++) {
            // Pick the element that results in the smallest 'nextVal'
            Element top = minHeap.poll();

            // Perform the operation
            top.currentValue = top.nextValue;
            top.nextValue = top.currentValue + top.originalValue;

            // Update the global maximum seen so far
            maxValue = Math.max(maxValue, top.currentValue);

            // Push it back into the heap to re-sort
            minHeap.add(top);
        }

        return maxValue;
    }
}
