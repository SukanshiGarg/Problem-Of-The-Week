class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class univalTreeCount {
    int count = 0;

    public int CountUniSubTrees(TreeNode node) {
        isUnival(node);
        return count;
    }

    public boolean isUnival(TreeNode node) {
        if (node == null) return true;

        boolean left = isUnival(node.left);
        boolean right = isUnival(node.right);  

        if (!left || !right) return false;

        if (node.left != null && node.left.val != node.val) return false;

        if (node.right != null && node.right.val != node.val) return false;

        count++;
        return true;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(0);
        root.left = new TreeNode(1);
        root.right = new TreeNode(0);
        root.right.left = new TreeNode(1);
        root.right.right = new TreeNode(0);
        root.right.left.left = new TreeNode(1);
        root.right.left.right = new TreeNode(1);

        univalTreeCount counter = new univalTreeCount();  
        System.out.println(counter.CountUniSubTrees(root)); 
    }
}
