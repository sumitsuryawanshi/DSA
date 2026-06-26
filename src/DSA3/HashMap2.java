package DSA3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

public class HashMap2 {
    static void main(String[] args) {
        int[] A={5, 17, 100, 11};
        int[] B={1,100};
//        5, 4, 4, 2, 1, 3
        System.out.println(Arrays.toString(solve(A,B)));

    }
    public static int[] solve(int[] A, int[] B) {
        int n = A.length;
        int m = B.length;
        int[] C = new int[n];
        int index = 0;
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int a : A) {
            map.put(a, map.getOrDefault(a, 0) + 1);
        }

        for (int b : B) {
            if(map.containsKey(b)){
                int freq = map.get(b);
                for (int i = 0; i < freq; i++) {
                    C[index++] = b;
                    map.remove(b);
                }
            }
        }

        ArrayList<Integer> list = new ArrayList<Integer>();
        for (int key : map.keySet()) {
            int freq = map.get(key);
            for (int i = 0; i < freq; i++) {
                list.add(key);
            }
        }
        

        Collections.sort(list);
        int position=index;
        for (int i = index; i < C.length; i++) {
            C[index] = list.get(i - position);
            index++;
        }
        return C;
    }
}
