package org.example;


import java.util.Scanner;
import java.util.Vector;

public class BSTRange {

    private static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    private Node root;

    public void insert(int value) {
        root = insert(root, value);
    }

    private Node insert(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }

        if (value < node.data) {
            node.left = insert(node.left, value);
        } else if (value > node.data) {
            node.right = insert(node.right, value);
        }

        return node;
    }

    public Vector<Integer> rangeSearch(int low, int high) {
        Vector<Integer> result = new Vector<>();
        rangeSearch(root, low, high, result);
        return result;
    }

    private void rangeSearch(Node node, int low, int high,
                             Vector<Integer> result) {
        if (node == null) {
            return;
        }

        if (node.data > low) {
            rangeSearch(node.left, low, high, result);
        }

        if (node.data > low && node.data < high) {
            result.add(node.data);
        }

        if (node.data < high) {
            rangeSearch(node.right, low, high, result);
        }
    }

    public static void main(String[] args) {
        BSTRange tree = new BSTRange();

        tree.insert(50);
        tree.insert(25);
        tree.insert(80);
        tree.insert(10);
        tree.insert(30);
        tree.insert(60);
        tree.insert(90);
        tree.insert(15);
        tree.insert(70);
        tree.insert(95);

        Scanner input = new Scanner(System.in);

        System.out.print("Enter low: ");
        int low = input.nextInt();

        System.out.print("Enter high: ");
        int high = input.nextInt();

        Vector<Integer> result = tree.rangeSearch(low, high);

        System.out.println(result);

        input.close();
    }
}

