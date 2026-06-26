package DSA3;
class TreeNode{
    int value;
    TreeNode left;
    TreeNode right;
    TreeNode(int value){
        this.value=value;
        this.left=this.right=null;
    }
}
public class LCA_Morris {
    static void main(String[] args) {
        TreeNode root=new TreeNode(15);
        root.left=new TreeNode(12);
        root.right=new TreeNode(20);
        root.left.left=new TreeNode(10);
        root.left.right=new TreeNode(14);
        root.right.left=new TreeNode(16);
        root.right.right=new TreeNode(27);
        root.left.left.left=new TreeNode(8);

        int B=8;
        int C=20;
        System.out.println(findLCA(root,B,C));
    }

    public static int findLCA(TreeNode root, int B, int C){
        if(root==null){
            return -1;
        }
        if(B<root.value && C< root.value){
            return findLCA(root.left,B,C);
        } else if (B> root.value && C> root.value) {
            return findLCA(root.right,B,C);
        }
        return root.value;
    }
}
