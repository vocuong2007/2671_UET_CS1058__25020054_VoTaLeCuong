public class Main {
    public static void main(String[] args) {
        GeneralTree tree = new GeneralTree();

        /*
         * Dựng cây ví dụ có dạng:
         *        Root (1)
         *       /   |    \
         *     A(2) B(3)  C(4)
         *     / \
         *  D(5) E(6)
         */

        // Nút gốc (ID 1)
        tree.root = new Node(1, "Root");

        // Các con của Root: A(2), B(3), C(4)
        Node nodeA = new Node(2, "Node A");
        Node nodeB = new Node(3, "Node B");
        Node nodeC = new Node(4, "Node C");

        tree.root.firstChild = nodeA;
        nodeA.nextSibling = nodeB;
        nodeB.nextSibling = nodeC;

        // Các con của A: D(5), E(6)
        Node nodeD = new Node(5, "Node D");
        Node nodeE = new Node(6, "Node E");

        nodeA.firstChild = nodeD;
        nodeD.nextSibling = nodeE;

        // Thực thi tìm parent của nút E (ID = 6)
        int targetId = 6;
        Node parentNode = tree.findParent(targetId);

        if (parentNode != null) {
            System.out.println("Parent cua node ID " + targetId + " la: " + parentNode.info + " (ID: " + parentNode.id + ")");
        } else {
            System.out.println("Khong tim me/cha cho node ID " + targetId + " (co the la root hoac node khong ton tai)");
        }
    }
}