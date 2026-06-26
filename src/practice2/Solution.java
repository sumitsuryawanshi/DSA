package practice2;class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}

public class Solution {

    public int getLevelDiff(Node root) {
        return calculateDiff(root, 1);
    }

    private int calculateDiff(Node node, int level) {
        // Base Case: empty node contributes 0 to the sum
        if (node == null) {
            return 0;
        }

        // Current node's contribution: positive if odd level, negative if even level
        int currentVal = (level % 2 != 0) ? node.data : -node.data;

        // Recursive calls to left and right children
        return currentVal + calculateDiff(node.left, level + 1) + calculateDiff(node.right, level + 1);
    }

    public static void main(String[] args) {
        // Constructing the example tree
        Node root = new Node(5);
        root.left = new Node(2);
        root.right = new Node(6);
        root.left.left = new Node(1);
        root.left.right = new Node(4);
        root.right.left = new Node(8);
        root.right.right = new Node(10);

        Solution sol = new Solution();
        System.out.println("Result: " + sol.getLevelDiff(root)); // Output: 20
    }
}