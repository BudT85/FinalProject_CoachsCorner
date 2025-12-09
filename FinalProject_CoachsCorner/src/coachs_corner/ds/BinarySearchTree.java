package coachs_corner.ds;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class BinarySearchTree<K extends Comparable<K>, V> {

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> left;
        Node<K, V> right;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node<K, V> root;
    private int size = 0;

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean containsKey(K key) {
        return get(key) != null;
    }

    public V get(K key) {
        Node<K, V> current = root;
        while (current != null) {
            int cmp = key.compareTo(current.key);
            if (cmp == 0) {
                return current.value;
            } else if (cmp < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    public void put(K key, V value) {
        root = putRecursive(root, key, value);
    }

    private Node<K, V> putRecursive(Node<K, V> node, K key, V value) {
        if (node == null) {
            size++;
            return new Node<>(key, value);
        }

        int cmp = key.compareTo(node.key);
        if (cmp == 0) {
            // update existing
            node.value = value;
        } else if (cmp < 0) {
            node.left = putRecursive(node.left, key, value);
        } else {
            node.right = putRecursive(node.right, key, value);
        }
        return node;
    }

    public void remove(K key) {
        if (!containsKey(key)) {
            throw new NoSuchElementException("Key not found: " + key);
        }
        root = removeRecursive(root, key);
        size--;
    }

    private Node<K, V> removeRecursive(Node<K, V> node, K key) {
        if (node == null) {
            return null;
        }

        int cmp = key.compareTo(node.key);
        if (cmp < 0) {
            node.left = removeRecursive(node.left, key);
        } else if (cmp > 0) {
            node.right = removeRecursive(node.right, key);
        } else {
            // found node
            if (node.left == null && node.right == null) {
                return null; // 0 children
            } else if (node.left == null) {
                return node.right; // 1 child
            } else if (node.right == null) {
                return node.left; // 1 child
            } else {
                // 2 children: find inorder successor (smallest in right subtree)
                Node<K, V> successor = findMin(node.right);
                node.key = successor.key;
                node.value = successor.value;
                node.right = removeRecursive(node.right, successor.key);
            }
        }
        return node;
    }

    private Node<K, V> findMin(Node<K, V> node) {
        Node<K, V> current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    /**
     * Returns all values in ascending key order.
     */
    public List<V> inOrderValues() {
        List<V> result = new ArrayList<>();
        inOrder(root, result);
        return result;
    }

    private void inOrder(Node<K, V> node, List<V> acc) {
        if (node == null) {
            return;
        }
        inOrder(node.left, acc);
        acc.add(node.value);
        inOrder(node.right, acc);
    }
}