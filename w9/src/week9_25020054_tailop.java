class Node {
    int id;
    String info;
    Node firstChild;
    Node nextSibling;  

    public Node(int id, String info) {
        this.id = id;
        this.info = info;
        this.firstChild = null;
        this.nextSibling = null;
    }
}

class GeneralTree {
    Node root;

    public GeneralTree() {
        this.root = null;
    }

    // 1. Hàm hỗ trợ tìm nút theo ID (dùng thuật toán DFS)
    public Node findNode(Node current, int targetId) {
        if (current == null) return null;
        if (current.id == targetId) return current;

        // Tìm trong các nút con (con trưởng và các em của con trưởng)
        Node found = findNode(current.firstChild, targetId);
        if (found != null) return found;

        // Tìm trong các nút em liền kề
        return findNode(current.nextSibling, targetId);
    }

    // 2. Hàm đệ quy hỗ trợ tìm parent của targetId trong cây xuất phát từ node 'current'
    private Node findParentHelper(Node current, int targetId) {
        if (current == null) return null;

        // Kiểm tra xem targetId có phải là một trong các con trực tiếp của current hay không
        Node child = current.firstChild;
        while (child != null) {
            if (child.id == targetId) {
                return current; // Nút hiện tại chính là parent
            }
            child = child.nextSibling; // Chuyển sang em liền kề
        }

        // Nếu không phải con trực tiếp, tìm tiếp ở các nhánh con (con trưởng)
        Node parentFound = findParentHelper(current.firstChild, targetId);
        if (parentFound != null) return parentFound;

        // Tìm tiếp ở các nhánh em liền kề
        return findParentHelper(current.nextSibling, targetId);
    }

    // 3. Hàm chính: Tìm parent của nút có id cho trước
    public Node findParent(int targetId) {
        if (root == null || root.id == targetId) {
            return null; // Cây rỗng hoặc node cần tìm là root (không có parent)
        }
        return findParentHelper(root, targetId);
    }
}
public class week9_25020054_tailop {
    public static void main(String[] args) {
        GeneralTree tree = new GeneralTree();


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