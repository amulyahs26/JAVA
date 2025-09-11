// Binary Tree in Java

class Node {
    int key;
    Node left, right;

    public Node(int item) {
        key = item;
        left = right = null;
    }
}

class BinaryTree {
    Node root;

    BinaryTree() {
        root = null;
    }

    BinaryTree(int key) {
        root = new Node(key);
    }

    // Traverse Preorder: Root → Left → Right
    public void traversePreOrder(Node node) {
        if (node != null) {
            System.out.print(node.key + " ");
            traversePreOrder(node.left);
            traversePreOrder(node.right);
        }
    }

    // Traverse Inorder: Left → Root → Right
    public void traverseInOrder(Node node) {
        if (node != null) {
            traverseInOrder(node.left);
            System.out.print(node.key + " ");
            traverseInOrder(node.right);
        }
    }

    // Traverse Postorder: Left → Right → Root
    public void traversePostOrder(Node node) {
        if (node != null) {
            traversePostOrder(node.left);
            traversePostOrder(node.right);
            System.out.print(node.key + " ");
        }
    }

    // Main method
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        // Create tree
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);

        System.out.print("Preorder traversal: ");
        tree.traversePreOrder(tree.root);

        System.out.print("\nInorder traversal: ");
        tree.traverseInOrder(tree.root);

        System.out.print("\nPostorder traversal: ");
        tree.traversePostOrder(tree.root);
    }
}
