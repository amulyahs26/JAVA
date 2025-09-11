import java.util.Scanner;

class binsearch{ 
    class Node{
        int key;
        Node left,right;

        public Node(int item){
            key=item;
            left=right=null;
        }
    }

    Node root;

    binsearch(){
        root=null;
    }
    void insert(int key){
        root=insertKey(root,key);
    }

    Node insertKey (Node root,int key){
        if(root==null){
            root=new Node(key);
            return root;

        }
        if(key< root.key)
            root.left= insertKey(root.left, key);
        else if(key> root.key)
            root.right=insertKey(root.right,key);
        return root;

    }
    void inorder(){
        inorderk(root);
    }
    void inorderk(Node root){
        if(root!= null){
            inorderk(root.left);
            System.out.println( root.key + " ");
            inorderk(root.right);
        }
    }

    void deletek(int key){
        root= deleter(root,key);
    }
    Node deleter(Node root,int key){
        if (root==null) return root;
        if (key<root.key){
            root.left = deleter(root.left, key);

        }else if(key>root.key){
            root.right=deleter(root.right, key);
        }else{
            if(root.left==null) return root.right;
            if(root.right==null) return root.left;
            root.key= minVal(root.right);
            root.right=deleter(root.right, root.key);
        }
        return root;
    }
    int minVal(Node root){
        int minv=root.key;
        while(root.left!=null){
            minv=root.left.key;
            root=root.left;
        }
        return minv;
    }
    public static void main(String[] args) {
        binsearch bst = new binsearch();
        Scanner ss = new Scanner(System.in);
        System.out.println("Enter the number of elements");
        int n = ss.nextInt();
        System.out.println("Enter the elements");
        for (int i = 0; i < n; i++) {
            int sc = ss.nextInt();
            bst.insert(sc);
        }
        System.out.println("BST inorder:");
        bst.inorder();
        System.out.println("How many elements to delete");
        int delcount = ss.nextInt();
        System.out.println("Enter " +delcount+ " elements to delete");
        for (int i=0; i< delcount ;i++){
            int del=ss.nextInt();
            bst.deletek(del);
            System.out.println("BST after deleting " +del+ ":");
            bst.inorder();
            System.out.println();
        }
    }

}
