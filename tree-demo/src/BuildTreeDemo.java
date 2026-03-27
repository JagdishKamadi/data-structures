import java.util.LinkedList;
import java.util.Queue;

public class BuildTreeDemo {
    public static void main(String[] args) {
        int[] preOrder = {1, 2, -1, -1, 3, 4, -1, -1, 5, -1, -1};
        Node root = buildTree(preOrder, new int[]{-1});
        System.out.println(root);

        System.out.println("PreOrder traversal");
        preOrderTraversal(root);
        System.out.println();

        System.out.println("InOrder traversal");
        inOrderTraversal(root);
        System.out.println();

        System.out.println("PostOrder traversal");
        postOrderTraversal(root);
        System.out.println();

        System.out.println("LevelOrder traversal");
        levelOrderTraversal(root);
        System.out.println();
    }

    private static Node buildTree(int[] preOrder, int[] index) {
        index[0]++;
        if (index[0] >= preOrder.length || preOrder[index[0]] == -1) {
            return null;
        }
        Node root = new Node(preOrder[index[0]]);
        root.left = buildTree(preOrder, index); // to build left part of tree
        root.right = buildTree(preOrder, index); // to build right part of tree
        return root;
    }

    private static void preOrderTraversal(Node root) {
        if (null == root) {
            return;
        }
        System.out.print(root.getData() + " ");
        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    private static void inOrderTraversal(Node root) {
        if (null == root) {
            return;
        }
        inOrderTraversal(root.left);
        System.out.print(root.getData() + " ");
        inOrderTraversal(root.right);
    }

    private static void postOrderTraversal(Node root) {
        if (null == root) {
            return;
        }
        postOrderTraversal(root.left);
        postOrderTraversal(root.right);
        System.out.print(root.getData() + " ");
    }

    private static void levelOrderTraversal(Node root) {
        Queue<Node> nodeQueue = new LinkedList<>();
        if (root != null) {
            nodeQueue.add(root);
        }

        while (!nodeQueue.isEmpty()) {
            Node current = nodeQueue.poll();
            System.out.print(current.getData() + " ");
            if (current.left != null) {
                nodeQueue.add(current.left);
            }
            if (current.right != null) {
                nodeQueue.add(current.right);
            }
        }
    }
}
