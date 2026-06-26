package practice;

import java.util.*;

public class Test7 {
    static void main() {
//        int[] A = {6, 2, 0, 4, 5};
//        int B = 3;
//        System.out.println(Arrays.toString(solve(A,B)));
//
//        System.out.println(partition(A));

//        int[] A = {1, 3, 5, 7, 9};
//        int[] B = {2, 4, 6, 8, 10, 12, 14};
//        System.out.println(findMedianSortedArray(A, B));

//        int[] A = {1, 3, -1, -3, 5, 3, 6, 7};
//        int B = 3;
//        System.out.println(Arrays.toString(solve11(A,B)));

//        int A=4;
//        System.out.println(Arrays.toString(solve12(A)));

        String A="abadbc";
        System.out.println(solve13(A));
    }

    public static String solve13(String A){
        int[] freq=new int[26];
        StringBuilder result=new StringBuilder();
        Queue<Character> queue=new LinkedList<>();
        for(char ch : A.toCharArray()){
            freq[ch-'a']++;
            queue.add(ch);
            while(!queue.isEmpty() && freq[queue.peek()-'a']>1){
                queue.poll();
            }
            if(!queue.isEmpty()){
                result.append(queue.peek());
            }else{
                result.append('#');
            }
        }
        return result.toString();
    }

    public static int[] solve12(int A){
        Queue<String> queue=new LinkedList<>();
        queue.add("1");
        queue.add("2");
        queue.add("3");
        int index=0;
        int[] result=new int[A];
        while(index<A){
            String number=queue.poll();
            result[index++]=Integer.parseInt(number);
            queue.add(number+"1");
            queue.add(number+"2");
            queue.add(number+"3");
        }
        return result;
    }

    public static int[] solve11(int[] A, int B) {
        int n = A.length;
        int[] result = new int[n - B + 1];
        Deque<Integer> deque = new LinkedList<>();

        for (int i = 0; i < n; i++) {
//            maintain n-B elements
            while (!deque.isEmpty() && deque.peekFirst() <= i - B) {
                deque.pollFirst();
            }

            while (!deque.isEmpty() && A[deque.peekLast()] <= A[i]) {
                deque.pollLast();
            }

            deque.addLast(i);

            if (!deque.isEmpty() && i >= B - 1) {
                result[i-B+1]=A[deque.peekFirst()];
            }
        }

        return result;
    }

    private static int matrixMedian(int[][] A) {
        int n = A.length;
        int m = A[0].length;
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            low = Math.min(low, A[i][0]);
            high = Math.max(high, A[i][m - 1]);
        }

        int desiredCount = (n * m + 1) / 2;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int count = 0;
//            Count the elements <= mid in each row
            for (int i = 0; i < n; i++) {
                count += countElements(A[i], mid);
            }
            if (count < desiredCount) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low;
    }

    private static int countElements(int[] row, int target) {
        int n = row.length;
        int low = 0, high = n - 1;
        int count = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (row[mid] <= target) {
                count = mid + 1;
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return count;
    }

    private static double findMedianSortedArray(int[] A, int[] B) {
        if (A.length > B.length) {
            return findMedianSortedArray(B, A);
        }

        int n = A.length, m = B.length;
        int low = 0, high = n;
        int half = (n + m + 1) / 2;

        while (low <= high) {
            int piA = (low + high) / 2;
            int piB = half - piA;

            int leftMaxA = piA > 0 ? A[piA - 1] : Integer.MIN_VALUE;
            int rightMinA = piA < n ? A[piA] : Integer.MAX_VALUE;
            int leftMaxB = piB > 0 ? B[piB - 1] : Integer.MIN_VALUE;
            int rightMinB = piB < m ? B[piB] : Integer.MAX_VALUE;

            if (leftMaxA <= rightMinB && leftMaxB <= rightMinA) {
//                We found the correct position.
                if ((n + m) % 2 == 0) {// Even length
                    return (double) (Math.max(leftMaxA, leftMaxB) + Math.min(rightMinA, rightMinB)) / 2;
                } else {// Odd length
                    return Math.max(leftMaxA, leftMaxB);
                }
            } else if (leftMaxA > rightMinB) {
//                We are too far right in A, move left.
                high = piA - 1;
            } else {
//                We are too far left in A, move right.
                low = piA + 1;
            }

        }
        return -1;
    }

    public static int partition(int[] A) {
        int n = A.length;
        int end = n - 1;
        int pivot = A[end];
        int i = 0, j = 0;
        while (j < end) {
            if (A[j] < pivot) {
                swap(A, i, j);
                i++;
                j++;
            } else {
                j++;
            }
        }
        swap(A, i, j);
        return i;
    }

    private static void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }

    private static int[] solve(int[] A, int B) {
        int n = A.length;
        int[] result = new int[n - B + 1];
        int index = 0;
        if (B > n) {
            return new int[0];
        }
        Map<Integer, Integer> map = new HashMap<>();
        int distinctCount = 0;
        for (int i = 0; i < B; i++) {
            map.put(A[i], map.getOrDefault(A[i], 0) + 1);
            if (map.get(A[i]) == 1) {
                distinctCount++;
            }
        }
        result[index++] = distinctCount;

        for (int i = B; i < n; i++) {
            int outgoing = A[i - B];
            if (map.get(outgoing) == 1) {
                distinctCount--;
                map.remove(outgoing);
            } else {
                map.put(outgoing, map.getOrDefault(outgoing, 0) - 1);
            }

            int incoming = A[i];
            map.put(incoming, map.getOrDefault(incoming, 0) + 1);
            if (map.get(incoming) == 1) {
                distinctCount++;
            }

            result[index++] = distinctCount;
        }
        return result;
    }
}
