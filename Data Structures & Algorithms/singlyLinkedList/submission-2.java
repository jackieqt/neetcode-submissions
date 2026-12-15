
class ListNode {
    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

class LinkedList {

    ListNode head;
    ListNode tail;
    int size = 0;

    public LinkedList() {
        head = null;
        tail = head;
    }

    public int get(int index) {
        int i = 0;

        ListNode curr = head;

        while (i < index && curr != null) {
            curr = curr.next;
            i++;
        }

        if (curr == null) {
            return -1;
        }

        return curr.val;
    }

    public void insertHead(int val) {
        ListNode newNode = new ListNode(val);
        if (head == null) {
            head = newNode;
            tail = head;
        }
        else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public void insertTail(int val) {
        ListNode newNode = new ListNode(val);

        if (head == null) {
            head = newNode;
            tail = head;
        }
        else {
            tail.next = newNode;
            tail = tail.next;
        }
        size++;
    }

    public boolean remove(int index) {
        if (head == null) {
            return false;
        }

        if (index == 0) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            size--;
            return true;
        }

        int i = 0;
        ListNode curr = head;

        while (i < index - 1 && curr != null) {
            curr = curr.next;
            i++;
        }

        if (curr == null || curr.next == null) {
            return false;
        }

        if (curr.next == tail) {
            tail = curr;
        }
        curr.next = curr.next.next;
        size--;

        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> vals = new ArrayList<>(size);

        ListNode curr = head;

        while(curr != null) {
            vals.add(curr.val);
            curr = curr.next;
        }

        return vals;
    }
}
