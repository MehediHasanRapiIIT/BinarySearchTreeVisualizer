package binary;

public class BinaryTree {

    Node root;

    public BinaryTree() {
        root = null;
    }

    public BinaryTree(Node root) {
        this.root = root;
    }

    //DFS Traversals

    //preorder Traversal

    public void preOrder(Node node){
        if (node == null){
            return;
        }
        System.out.print(node.data + "->");
        preOrder(node.left);
        preOrder(node.right);
    }

    //inorder Traversal
    public void inOrder(Node node){
        if (node == null){
            return;
        }
        inOrder(node.left);
        System.out.print(node.data + "->");
        inOrder(node.right);
    }

    //postorder Traversal
    public void postOrder(Node node){
        if (node == null){
            return;
        }
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.data + "->");
    }


}
