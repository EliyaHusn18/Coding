package HeapAndSplay;
import java.util.PriorityQueue;

class MinHeap {
    private PriorityQueue<Integer> heap;
    public MinHeap() {
        heap = new PriorityQueue<>();
    }

    // Insert new delivery distance
    public void insert(int distance) {
        heap.add(distance);
        System.out.println("Added delivery distance: " + distance + " km");
    }

    // Remove and return shortest delivery distance
    public int extractMin() {
        if (heap.isEmpty()) {
            System.out.println("No routes available.");
            return -1;
        }
        return heap.poll();
    }
    public void displayHeap() {
        System.out.println("Current delivery priorities (shortest first): " + heap);
    }
}

// -------- SPLAY TREE IMPLEMENTATION --------
class SplayTree {

    class Node {
        String key;
        Node left, right;
        Node(String item) { key = item; }
    }

    private Node root;

    // Rotate right
    private Node rightRotate(Node x) {
        Node y = x.left;
        x.left = y.right;
        y.right = x;
        return y;
    }

    // Rotate left
    private Node leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }

    // Splay operation to bring key to root
    private Node splay(Node root, String key) {
        if (root == null || root.key.equals(key)) return root;

        // Key in left subtree
        if (key.compareTo(root.key) < 0) {
            if (root.left == null) return root;
            if (key.compareTo(root.left.key) < 0) {
                root.left.left = splay(root.left.left, key);
                root = rightRotate(root);
            } else if (key.compareTo(root.left.key) > 0) {
                root.left.right = splay(root.left.right, key);
                if (root.left.right != null)
                    root.left = leftRotate(root.left);
            }
            return (root.left == null) ? root : rightRotate(root);
        } 
        // Key in right subtree
        else {
            if (root.right == null) return root;
            if (key.compareTo(root.right.key) < 0) {
                root.right.left = splay(root.right.left, key);
                if (root.right.left != null)
                    root.right = rightRotate(root.right);
            } else if (key.compareTo(root.right.key) > 0) {
                root.right.right = splay(root.right.right, key);
                root = leftRotate(root);
            }
            return (root.right == null) ? root : leftRotate(root);
        }
    }

    // Insert new medical supply
    public void insert(String key) {
        if (root == null) {
            root = new Node(key);
            return;
        }
        root = splay(root, key);
        if (key.compareTo(root.key) < 0) {
            Node newNode = new Node(key);
            newNode.right = root;
            newNode.left = root.left;
            root.left = null;
            root = newNode;
        } else if (key.compareTo(root.key) > 0) {
            Node newNode = new Node(key);
            newNode.left = root;
            newNode.right = root.right;
            root.right = null;
            root = newNode;
        }
    }
    // Search for a supply and splay it to the root
    public boolean search(String key) {
        root = splay(root, key);
        return root != null && root.key.equals(key);
    }
    public void showRoot() {
        if (root != null)
            System.out.println("Most recently accessed supply: " + root.key);
    }
}
public class _Heap_Splay_Demo {
    public static void main(String[] args) {
        // Min-Heap Example
        System.out.println("---- Min-Heap Example ----");
        MinHeap deliveries = new MinHeap();
        deliveries.insert(25);
        deliveries.insert(10);
        deliveries.insert(15);
        deliveries.displayHeap();
        System.out.println("Next delivery (shortest distance): " + deliveries.extractMin() + " km");
        deliveries.displayHeap();

        // Splay Tree Example
        System.out.println("\n---- Splay Tree Example ----");
        SplayTree supplies = new SplayTree();
        supplies.insert("Bandages");
        supplies.insert("Painkillers");
        supplies.insert("Antibiotics");
        supplies.insert("Water Bottles");

        // Access frequently used supply
        supplies.search("Painkillers");
        supplies.showRoot();
    }
}
