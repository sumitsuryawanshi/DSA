package practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Test6 {
    static void main() {
//        int[] A={7,1,4,9,2,8,3};
//        System.out.println(secondMax(A));

//        int[][] matrix = {
//                {1, 2, 3},
//                {4, 5, 6},
//                {7, 8, 9}
//        };
//        System.out.println(Arrays.deepToString(solve2(matrix)));
//        String A="111011101";
//        System.out.println(solve(A));
//        int[] A = {0, 2, 5, 7};
//        System.out.println(findMinXor(A));
//        System.out.println(5>>1);

        System.out.println(Arrays.deepToString(towerOfHanoi(2)));
    }

    public static ArrayList<int[]> moves;
    public static int[][] towerOfHanoi(int A) {
        moves = new ArrayList<>();
        // Move A disks from Tower 1 to Tower 3 using Tower 2 as helper
        solveHanoi(A, 1, 3, 2);

        // Convert ArrayList to 2D array
        int[][] result = new int[moves.size()][3];
        for (int i = 0; i < moves.size(); i++) {
            result[i] = moves.get(i);
        }
        return result;
    }

    private static void solveHanoi(int disk, int source, int destination, int helper) {
        if (disk == 0) return;

        // Step 1: Move A-1 disks from source to helper
        solveHanoi(disk - 1, source, helper, destination);

        // Step 2: Move the current disk to destination
        moves.add(new int[]{disk, source, destination});

        // Step 3: Move the A-1 disks from helper to destination
        solveHanoi(disk - 1, helper, destination, source);
    }

    public static int findMinXor(int[] A) {
        int minXor = Integer.MAX_VALUE;
        Arrays.sort(A);
        for (int i = 0; i < A.length - 1; i++) {
            int xorValue = (A[i] ^ A[i + 1]);
            minXor = Math.min(xorValue, minXor);
        }
        return minXor;
    }

    public static int solve(String A) {
        int n = A.length();

        int[] pf = new int[n];
        pf[0] = A.charAt(0) == '0' ? 0 : 1;
        for (int i = 1; i < n; i++) {
            if (A.charAt(i) == '1') {
                pf[i] = pf[i - 1] + 1;
            }
        }

        int[] sf = new int[n];
        sf[n - 1] = A.charAt(n - 1) == '0' ? 0 : 1;
        for (int i = n - 2; i >= 0; i--) {
            if (A.charAt(i) == '1') {
                sf[i] = sf[i + 1] + 1;
            }
        }

        int count = 0;
        int ones = 0;

        for (int i = 0; i < n; i++) {
            if (A.charAt(i) == '1') {
                ones++;
            }
        }
        if (A.charAt(0) == '0') {
            count = Math.max(count, ones > sf[1] ? sf[1] + 1 : sf[1]);
        }
        if (A.charAt(n - 1) == '0') {
            count = Math.max(count, ones > pf[n - 2] ? pf[n - 2] + 1 : pf[n - 2]);
        }
        for (int i = 1; i < n - 1; i++) {
            count = Math.max(count, ones > pf[i - 1] + sf[i + 1] ? pf[i - 1] + sf[i + 1] + 1 : pf[i - 1] + sf[i + 1]);
        }
        return count;
    }

    private static int[][] solve2(int[][] A) {
        int n = A.length;
        int size = n * 2 - 1;
        int[][] result = new int[size][n];
        int rowIdx = 0;
//        Anti diagonals starting from the first row.
        for (int j = 0; j < n; j++) {
            int r = 0, c = j;
            int colIdx = 0;
            while (c >= 0 && r < n) {
                result[rowIdx][colIdx++] = A[r][c];
                r++;
                c--;
            }
            rowIdx++;
        }

//        Anti diagonals starting from the last column(skipping the top).
        for (int i = 1; i < n; i++) {
            int r = i, c = n - 1;
            int colIdx = 0;
            while (c >= 0 && r < n) {
                result[rowIdx][colIdx++] = A[r][c];
                r++;
                c--;
            }
            rowIdx++;
        }
        return result;
    }

    private static String perfectNumber(int A) {
        Queue<String> queue = new LinkedList<>();
        queue.add("1");
        queue.add("2");

        String currentHalf = "";
        int count = 0;
        while (!queue.isEmpty()) {
            currentHalf = queue.poll();
            count++;
            if (count == A) {
                return currentHalf + new StringBuffer(currentHalf).reverse().toString();
            }
            queue.add(currentHalf + "1");
            queue.add(currentHalf + "2");
        }
        return "";
    }


    private static int secondMax(int[] A) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int a : A) {
            if (a > max) {
                secondMax = max;
                max = a;
            } else if (a > secondMax && a < max) {
                secondMax = a;
            }
        }
        return secondMax;
    }
}
