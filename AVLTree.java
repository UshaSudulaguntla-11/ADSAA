import java.io.*;
import java.util.*;

class AVLNode {
    int key, height;
    AVLNode left, right;

    AVLNode(int key) {
        this.key = key;
        this.height = 0;
        left = right = null;
    }
}

public class AVLTree {
    AVLNode root;

    public AVLTree() {
        root = null;
    }

    int height(AVLNode node) {
        return (node == null) ? -1 : node.height;
    }

    // Rotations
    AVLNode rotateWithLeftChild(AVLNode k2) {
        AVLNode k1 = k2.left;
        k2.left = k1.right;
        k1.right = k2;

        k2.height = Math.max(height(k2.left), height(k2.right)) + 1;
        k1.height = Math.max(height(k1.left), height(k1.right)) + 1;

        return k1;
    }

    AVLNode rotateWithRightChild(AVLNode k1) {
        AVLNode k2 = k1.right;
        k1.right = k2.left;
        k2.left = k1;

        k1.height = Math.max(height(k1.left), height(k1.right)) + 1;
        k2.height = Math.max(height(k2.left), height(k2.right)) + 1;

        return k2;
    }

    AVLNode doubleRotateWithLeftChild(AVLNode k3) {
        k3.left = rotateWithRightChild(k3.left);
        return rotateWithLeftChild(k3);
    }

    AVLNode doubleRotateWithRightChild(AVLNode k1) {
        k1.right = rotateWithLeftChild(k1.right);
        return rotateWithRightChild(k1);
    }

    // Insert
    AVLNode insert(int key, AVLNode node) {
        if (node == null)
            return new AVLNode(key);

        if (key < node.key) {
            node.left = insert(key, node.left);

            if (height(node.left) - height(node.right) == 2) {
                if (key < node.left.key)
                    node = rotateWithLeftChild(node);
                else
                    node = doubleRotateWithLeftChild(node);
            }
        } else if (key > node.key) {
            node.right = insert(key, node.right);

            if (height(node.right) - height(node.left) == 2) {
                if (key > node.right.key)
                    node = rotateWithRightChild(node);
                else
                    node = doubleRotateWithRightChild(node);
            }
        }

        node.height = Math.max(height(node.left), height(node.right)) + 1;
        return node;
    }

    void insert(int key) {
        root = insert(key, root);
    }

    // Find Min
    AVLNode findMin(AVLNode node) {
        if (node == null)
            return null;
        while (node.left != null)
            node = node.left;
        return node;
    }

    // Delete
    AVLNode delete(int key, AVLNode node) {
        if (node == null)
            return null;

        if (key < node.key) {
            node.left = delete(key, node.left);
        } else if (key > node.key) {
            node.right = delete(key, node.right);
        } else {
            if (node.left != null && node.right != null) {
                AVLNode min = findMin(node.right);
                node.key = min.key;
                node.right = delete(min.key, node.right);
            } else {
                node = (node.left != null) ? node.left : node.right;
            }
        }

        if (node == null)
            return null;

        node.height = Math.max(height(node.left), height(node.right)) + 1;

        // Rebalance
        if (height(node.left) - height(node.right) == 2) {
            if (height(node.left.left) >= height(node.left.right))
                node = rotateWithLeftChild(node);
            else
                node = doubleRotateWithLeftChild(node);
        } else if (height(node.right) - height(node.left) == 2) {
            if (height(node.right.right) >= height(node.right.left))
                node = rotateWithRightChild(node);
            else
                node = doubleRotateWithRightChild(node);
        }

        return node;
    }

    void delete(int key) {
        root = delete(key, root);
    }

    // Inorder Traversal to File
    void writeInOrder(AVLNode node, FileWriter fw) throws IOException {
        if (node != null) {
            writeInOrder(node.left, fw);
            fw.write(node.key + " ");
            writeInOrder(node.right, fw);
        }
    }

    void writeInOrderToFile(FileWriter fw) throws IOException {
        writeInOrder(root, fw);
        fw.close();
    }

    public static void main(String[] args) throws Exception {
        AVLTree avl = new AVLTree();

        Scanner sc = new Scanner(new File("input.txt"));
        while (sc.hasNextInt()) {
            avl.insert(sc.nextInt());
        }
        sc.close();

        FileWriter fw = new FileWriter("output.txt");
        avl.writeInOrderToFile(fw);

        System.out.println("File created successfully");
    }
}