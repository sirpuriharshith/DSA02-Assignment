class SplayTree {

    // Node class
    class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
            left = right = null;
        }
    }

    Node root;

    // Right Rotate
    Node rightRotate(Node x) {
        Node y = x.left;
        x.left = y.right;
        y.right = x;
        return y;
    }

    // Left Rotate
    Node leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }

    // Splay operation
    Node splay(Node root, int key) {

        if (root == null || root.key == key)
            return root;

        // Key lies in left subtree
        if (key < root.key) {

            if (root.left == null)
                return root;

            // Zig-Zig (Left Left)
            if (key < root.left.key) {
                root.left.left = splay(root.left.left, key);
                root = rightRotate(root);
            }

            // Zig-Zag (Left Right)
            else if (key > root.left.key) {
                root.left.right = splay(root.left.right, key);

                if (root.left.right != null)
                    root.left = leftRotate(root.left);
            }

            return (root.left == null) ? root : rightRotate(root);
        }

        // Key lies in right subtree
        else {

            if (root.right == null)
                return root;

            // Zag-Zig (Right Left)
            if (key < root.right.key) {
                root.right.left = splay(root.right.left, key);

                if (root.right.left != null)
                    root.right = rightRotate(root.right);
            }

            // Zag-Zag (Right Right)
            else if (key > root.right.key) {
                root.right.right = splay(root.right.right, key);
                root = leftRotate(root);
            }

            return (root.right == null) ? root : leftRotate(root);
        }
    }

    // Insert a profile ID
    Node insert(Node root, int key) {

        if (root == null)
            return new Node(key);

        root = splay(root, key);

        if (root.key == key)
            return root;

        Node newNode = new Node(key);

        if (key < root.key) {
            newNode.right = root;
            newNode.left = root.left;
            root.left = null;
        } else {
            newNode.left = root;
            newNode.right = root.right;
            root.right = null;
        }

        return newNode;
    }

    // Access/Search profile and move it to root
    void accessProfile(int key) {
        root = splay(root, key);

        if (root != null && root.key == key)
            System.out.println("Profile " + key + " accessed and moved to root.");
        else
            System.out.println("Profile " + key + " not found.");
    }

    // Preorder traversal
    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.key + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // Main method
    public static void main(String[] args) {
        SplayTree tree = new SplayTree();

        int[] profiles = {50, 30, 70, 20, 40, 60, 80};

        // Insert profile IDs
        for (int id : profiles) {
            tree.root = tree.insert(tree.root, id);
        }

        System.out.println("Preorder before access:");
        tree.preorder(tree.root);

        // Access profile 40
        tree.accessProfile(40);

        System.out.println("\nPreorder after accessing profile 40:");
        tree.preorder(tree.root);
    }
}