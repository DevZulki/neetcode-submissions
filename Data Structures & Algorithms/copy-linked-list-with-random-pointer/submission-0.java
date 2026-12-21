

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null)
            return null;

        Map<Node, Node> copies = new HashMap<>();

        // 1. create a copy of every node (values only)
        for (Node cur = head; cur != null; cur = cur.next) {
            copies.put(cur, new Node(cur.val));
        }

        // 2. wire up next and random pointers using the map
        for (Node cur = head; cur != null; cur = cur.next) {
            Node copy = copies.get(cur);
            copy.next = copies.get(cur.next); // get(null) returns null
            copy.random = copies.get(cur.random); // get(null) returns null
        }

        return copies.get(head);
    }
}
