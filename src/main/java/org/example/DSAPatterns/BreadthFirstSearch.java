package org.example.DSAPatterns;

import java.util.*;

public class BreadthFirstSearch {

    public static void main(String[] args) {
        binaryTreeLevelOrderTraversal();
    }

    private static void binaryTreeLevelOrderTraversal() {
        System.out.println("--------->>>>binaryTreeLevelOrderTraversal");
        /*Traverse tree level by level.
        * Sample output = [[1], [2, 3], [4, 5, 6, 7]]
        * Tree visual :
        *           1
                  /   \
                 2     3
                / \   / \
               4   5 6   7
        * */

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        List<List<Integer>> nodeDataByLevel = new ArrayList<>();

        while (!queue.isEmpty()) {

            int size = queue.size();
            List<Integer> currentLevelList = new ArrayList<>();

            //Loop taken because of output. So the value can be added by each level. otherwise data would be
            // [1,2,3,4,5,6,7]

            for (int i = 0; i < size; i++) {
                TreeNode current = queue.poll();

                currentLevelList.add(current.data);

                if (current.left != null) {
                    queue.offer(current.left);
                }

                if (current.right != null) {
                    queue.offer(current.right);
                }
            }
            nodeDataByLevel.add(currentLevelList);

        }

        System.out.println(nodeDataByLevel);
    }

}

class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    public TreeNode(int data) {
        this.data = data;
    }
}