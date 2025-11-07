package bst;

public class BST {

    private Node root;

    public Node getRoot() {
        return root;
    }

    public void setRoot(Node root) {
        this.root = root;
    }

    public BST() {
        this.root = null;
    }

    // Insert method
    private Node insert(Node root, int data){
        if(root == null){
            Node node = new Node(data);
            return node;
        }

        if(data < root.data){
            root.left = insert(root.left, data);
        } else if(data > root.data){
            root.right = insert(root.right, data);
        }

        return root;
    }

    public void insert(int data){
        root = this.insert(root, data);
    }

    //delete method
    private Node delete(Node root, int data){
        if(root == null){
            return null;
        }

        if(data <root.data){
            root.left = delete(root.left, data);
        }else if(data > root.data){
            root.right = delete(root.right, data);
        }else{
            //Node no child
            if(root.left == null && root.right == null){
                return null;
            }
            //Node with one child
            if(root.left == null) {
                return root.right;
            }else if(root.right == null) {
                return root.left;
            }else{
                //Node with two children
                Node successor = findMin(root.right);
                root.data = successor.data;
                root.right = delete(root.right, successor.data);

            }


        }
        return root;
    }

    public void delete(int data){
        root = this.delete(root, data);
    }

    private Node findMin(Node root){
        while(root.left != null){
            root = root.left;
        }
        return root;
    }

    // Search method

    private boolean search(Node root, int data){
        if(root == null){
            return false;
        }

        if(data == root.data){
            return true;
        }else if(data < root.data){
            return search(root.left, data);
        }else{
            return search(root.right, data);
        }
    }

    public boolean search(int data){
        return search(root, data);
    }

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
