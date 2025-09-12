package dsa.binarytree;

import java.util.ArrayList;
import java.util.List;

public class BinaryTreeImpl {
    public static List<Character> preorderTraversal(BinaryTreeNode root, ArrayList<Character> result) {
        if(root == null){
            return result;
        } else{
            result.add((char) root.getData());
        }
        preorderTraversal(root.getLeft(), result);
        preorderTraversal(root.getRight(), result);
        return result;
    }

    /*
                A
               / \
              B   C
             /   / \
            D   E   F
                 \
                  G
     */

    public static List<Character> inorderTraversal(BinaryTreeNode root, ArrayList result) {
        preorderTraversal(root.getLeft(), result);
        if(root == null){
            return result;
        } else{
            result.add((char) root.getData());
        }
        preorderTraversal(root.getRight(), result);
        return result;
    }

    public static List<Character> postorderTraversal(BinaryTreeNode root, ArrayList result) {

        preorderTraversal(root.getLeft(), result);
        preorderTraversal(root.getRight(), result);
        if(root == null){
            return result;
        } else{
            result.add((char) root.getData());
        }
        return result;
    }

    public static void main(String[] args) {

        BinaryTreeNode binaryTreeNode = new BinaryTreeNode();
        binaryTreeNode.setData('A');
        binaryTreeNode.setLeft(new BinaryTreeNode('B'));
        binaryTreeNode.setRight(new BinaryTreeNode('C'));
        binaryTreeNode.getLeft().setLeft(new BinaryTreeNode('D'));
        binaryTreeNode.getRight().setLeft(new BinaryTreeNode('E'));
        binaryTreeNode.getRight().setRight(new BinaryTreeNode('F'));
        binaryTreeNode.getRight().getLeft().setRight(new BinaryTreeNode('G'));

        ArrayList<Character> preorderList = new ArrayList<>();
        System.out.println("preorderTraversal " + preorderTraversal(binaryTreeNode, preorderList));

        ArrayList<Character> postOrderList = new ArrayList<>();
        System.out.println("postorderTraversal " + postorderTraversal(binaryTreeNode, postOrderList));

        ArrayList<Character> inorderList = new ArrayList<>();
        System.out.println("inorderTraversal " + inorderTraversal(binaryTreeNode, inorderList));
    }
}
