

public class TreeSolutions 
{
    public static TreeNode createABinaryTree() 
    {
        TreeNode root = new TreeNode(10);

        // children of root node
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        // second generation or 2nd level
        // children of first left child of root
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(60);

        // children of first right child of root
        root.right.left = new TreeNode(90); 
        root.right.right = new TreeNode(100);

        return root;
    }
    //print the tree bad code(is good but not scalable)
    public static void printTreeBadCode(TreeNode root) 
    {
        if (root == null)
            return;

        System.out.println(root.data);

        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);

        System.out.println(root.right.left.data);
        System.out.println(root.right.right.data);

    }
    
    //print the tree
    public static void printTree(TreeNode root) 
    {
        if (root == null)
            return;

        System.out.println(root.data);

        printTree(root.left);
        printTree(root.right);
    }

    //preorder traversal of the tree
    public static void preOrderprintTree(TreeNode root)
    {
        if (root == null)
            return; 

        System.out.print(" "+root.data);

        preOrderprintTree(root.left);
        preOrderprintTree(root.right);
    }   

    //inorder traversal of the tree
    public static void inOrderprintTree(TreeNode root)
    {
        if (root == null)
            return;

        inOrderprintTree(root.left);
        System.out.print(" "+root.data);
        inOrderprintTree(root.right);
    }

    //postorder traversal of the tree
    public static void postOrderprintTree(TreeNode root)
    {
        if (root == null)
            return;

        postOrderprintTree(root.left);
        postOrderprintTree(root.right);

        System.out.print(" " + root.data);
    }

    public static int getCountPrintTree(TreeNode root)
    {
        if(root == null)
            return 0;

        int leftCount = getCountPrintTree(root.left);
        int rightCount = getCountPrintTree(root.right);

        int myOwnCount = 1;
        int intTotalCount = myOwnCount + leftCount + rightCount;

        return intTotalCount;
    }

    //hardcode
    public static int getCountPrintTreehard(TreeNode root) 
    {
        if(root == null) return 0;
        return 1 + getCountPrintTreehard(root.left) + getCountPrintTreehard(root.right);
    }

    //is key found in the tree return true
    public static boolean isKeyFoundInTree(TreeNode root, int key) 
    {
        if (root == null) return false;
        if (root.data == key) return true;
 
        boolean isKeyFoundInLeftSubtree = isKeyFoundInTree(root.left, key);
        if (isKeyFoundInLeftSubtree)        
            return true;

        boolean isKeyFoundInRightSubtree = isKeyFoundInTree(root.right, key);
        return isKeyFoundInRightSubtree;

    }

    //max value in the tree
    public static int getMaxValueInTree(TreeNode root)
    {
        if (root == null) return Integer.MIN_VALUE;

        int leftMax = getMaxValueInTree(root.left);
        int rightMax = getMaxValueInTree(root.right);   

        int maxValue = Math.max(root.data, Math.max(leftMax, rightMax));
        return maxValue;
    }

    //min value in the tree
    public static int getMinValueInTree(TreeNode root)
    {
        if (root == null) return Integer.MAX_VALUE; 

        int leftMin = getMinValueInTree(root.left);
        int rightMin = getMinValueInTree(root.right);

        int minValue = Math.min(root.data, Math.min(leftMin, rightMin));
        return minValue;
    }

    //sum of nodes in the tree
    public static int getSumOfNodesInTree(TreeNode root)
    {
        if (root == null) return 0; 

        int leftSum = getSumOfNodesInTree(root.left);
        int rightSum = getSumOfNodesInTree(root.right);

        int totalSum = root.data + leftSum + rightSum;
        return totalSum;    
    }

    //main method
    public static void main(String[] args) 
    {
        TreeNode root = createABinaryTree();
        System.out.println(root);
        // printTreeBadCode(root)
        printTreeBadCode(root);

        //print the tree
        printTree(root);

        //pre, in, and post
        System.out.println("Pre-order Traversal:");
        preOrderprintTree(root);

        System.out.println("\nIn-order Traversal:");
        inOrderprintTree(root);

        System.out.println("\nPost-order Traversal:");
        postOrderprintTree(root);
        System.err.println();

        int count = getCountPrintTree(root);
        System.err.println("\n count the node are good code : "+ getCountPrintTree(root));

        int countHard = getCountPrintTreehard(root);
        System.err.println("\n count the node are hard code : "+ getCountPrintTreehard(root));

        int key = 100;
        boolean isKeyFound = isKeyFoundInTree(root, key);
        if (isKeyFound)
            System.out.println("\nKey " + key + ": true");
        else
            System.out.println("\nKey " + key + ": false"); 

        int maxValue = getMaxValueInTree(root);
        System.out.println("\nMax value in the tree: " + maxValue);

        int minValue = getMinValueInTree(root);
        System.out.println("\nMin value in the tree: " + minValue);

        int sumOfNodes = getSumOfNodesInTree(root);
        System.out.println("\nSum of nodes in the tree: " + sumOfNodes);

    }
    
}
