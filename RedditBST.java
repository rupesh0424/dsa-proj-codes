class Node {
    int upvotes;
    Node left, right;

    Node(int value) {
        upvotes = value;
        left = right = null;
    }
}

public class RedditBST {

    Node root;

    // Insert into BST
    Node insert(Node root, int value) {
        if (root == null)
            return new Node(value);

        if (value <= root.upvotes)
            root.left = insert(root.left, value);
        else
            root.right = insert(root.right, value);

        return root;
    }

    // Inorder Traversal
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.upvotes + " ");
            inorder(root.right);
        }
    }

    // Calculate Height
    int height(Node root) {
        if (root == null)
            return 0;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    public static void main(String[] args) {

        RedditBST bst = new RedditBST();

        // Simulating Reddit comments with 0 upvotes
        int comments[] = {0, 0, 0, 0, 0, 0};

        for (int comment : comments) {
            bst.root = bst.insert(bst.root, comment);
        }

        System.out.println("Inorder Traversal of BST:");
        bst.inorder(bst.root);

        System.out.println("\n\nHeight of BST: " + bst.height(bst.root));

        System.out.println("\nObservation:");
        System.out.println("BST becomes skewed like a linked list.");
        System.out.println("Worst Case Search Complexity = O(n)");
        System.out.println("Worst Case Insertion Complexity = O(n)");
    }
}