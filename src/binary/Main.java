package binary;

public class Main {
    public static void main(String[] args) {
        //tree creation



        //root node
        Node root = new Node(1);
        //left subtree
        Node left = new Node(2);
        //right subtree
        Node right = new Node(3);

        BinaryTree binaryTree = new BinaryTree(root);
        binaryTree.root.left = left;
        binaryTree.root.right = right;

        Node node4 = new Node(4);
        Node node5 = new Node(5);

        binaryTree.root.left.left = node4;
        binaryTree.root.left.right = node5;

        Node node6 = new Node(6);
        binaryTree.root.right.right = node6;

        System.out.print("Preorder Traversal: ");

        binaryTree.preOrder(binaryTree.root);

        System.out.println();
        System.out.print("Inorder Traversal: ");

        binaryTree.inOrder(binaryTree.root);
        System.out.println();
        System.out.print("Postorder Traversal: ");

        binaryTree.postOrder(binaryTree.root);

    }
}
