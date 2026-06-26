package practice;

import java.util.Arrays;

public class DynamicProgramming3 {
    static class Item {
        double value, weight, proteinPerGram;

        Item(double value, double weight) {
            this.value = value;
            this.weight = weight;
            this.proteinPerGram = value / weight;
        }

        @Override
        public String toString() {
            return "Item{" +
                    "value=" + value +
                    ", weight=" + weight +
                    ", proteinPerGram=" + proteinPerGram +
                    '}';
        }
    }

    static void main() {
        int[] value = {6,7};
        int[] weight = {5,5};
        int capacity = 10;

        System.out.println(solve3(value, weight, capacity));

    }

    public static int solve3(int[] value, int[] weight, int capacity){
        int[] dp=new int[capacity+1];
        for(int i=0;i<value.length;i++){
            for(int j=weight[i];j<=capacity;j++){
                dp[j]=Math.max(dp[j],value[i]+dp[j-weight[i]]);
            }
        }
        return dp[capacity];
    }

//    0-1 knapsack
    public static int solve2(int[] value, int[] weight, int capacity) {
        int[] dp=new int[capacity+1];
        for(int i=0;i<value.length;i++){
            for(int j=capacity;j>=weight[i];j--){
                dp[j]=Math.max(dp[j],value[i]+dp[j-weight[i]]);
            }
        }
        return dp[capacity];
    }



    public static int solve(int[] value, int[] weight, int capacity) {
        int n = value.length;
        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            items[i] = new Item(value[i], weight[i]);
        }
        Arrays.sort(items, (a, b) -> Double.compare(b.proteinPerGram, a.proteinPerGram));
        double maxValue = 0d;

        for (Item item : items) {
            if (capacity >= item.weight) {
                maxValue += item.value;
                capacity -= item.weight;
            } else {
                maxValue += capacity * item.proteinPerGram;
                break;
            }
        }
        return (int)(Math.round(maxValue*100));
    }
}
