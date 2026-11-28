class LinkedList {
    private class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    private Node dummy;
    private Node tail;
    private int size;

    public LinkedList() {
        dummy = new Node(-1);
        tail = dummy;
        size = 0;
    }

    public int get(int i) {
        if (i < 0 || i >= size) {
            return -1;
        }
        Node curr = dummy.next;
        for (int k = 0; k < i; k++) {
            curr = curr.next;
        }
        return curr.val;
    }

    public void insertHead(int val) {
        Node node = new Node(val);
        node.next = dummy.next;
        dummy.next = node;
        if (tail == dummy) {
            tail = node;
        }
        size++;
    }

    public void insertTail(int val) {
        tail.next = new Node(val);
        tail = tail.next;
        size++;
    }

    public boolean remove(int i) {
        if (i < 0 || i >= size) {
            return false;
        }
        Node prev = dummy;
        for (int k = 0; k < i; k++) {
            prev = prev.next;
        }
        if (prev.next == tail) {
            tail = prev;
        }
        prev.next = prev.next.next;
        size--;
        return true;
    }

    public java.util.ArrayList<Integer> getValues() {
        java.util.ArrayList<Integer> values = new java.util.ArrayList<>();
        Node curr = dummy.next;
        while (curr != null) {
            values.add(curr.val);
            curr = curr.next;
        }
        return values;
    }
}