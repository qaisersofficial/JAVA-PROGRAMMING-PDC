public class Q4_10_LongestConsecutiveBinaryTreePath {
    static class Node {
        int value;
        Node left, right;
        Node(int value) { this.value = value; }
    }

    static int longestPath(Node root) {
        return longestFrom(root, 0, 0);
    }

    static int longestFrom(Node node, int previousValue, int currentLength) {
        if (node == null) return currentLength;
        if (currentLength == 0 || node.value == previousValue + 1)
            currentLength++;
        else
            currentLength = 1;

        int left = longestFrom(node.left, node.value, currentLength);
        int right = longestFrom(node.right, node.value, currentLength);
        return Math.max(currentLength, Math.max(left, right));
    }

    public static void main(String[] args) {
        // Example path: 1 -> 2 -> 3 -> 4
        Node root = new Node(1);
        root.right = new Node(2);
        root.right.right = new Node(3);
        root.right.right.right = new Node(4);
        root.left = new Node(7);

        System.out.println("Length of the longest consecutive sequence path: "
                + longestPath(root));
    }
}
