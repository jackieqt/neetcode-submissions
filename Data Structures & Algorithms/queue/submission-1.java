class Node {
    int value;
    Node next;
    Node prev;

    public Node(int value) {
        this.value = value;
        this.next = null;
        this.prev = null;
    }
}

class Deque {

    Node tempHead;
    Node tempTail;

    public Deque() {
        this.tempHead = new Node(-1);
        this.tempTail = new Node(-1);

        this.tempHead.next = this.tempTail;
        this.tempTail.prev = this.tempHead;
    }

    public boolean isEmpty() {
        return this.tempHead.next == this.tempTail;
    }

    // Add to end of queue       
    public void append(int value) {
       Node newNode = new Node(value);
       newNode.next = this.tempTail;
       newNode.prev = this.tempTail.prev;
       this.tempTail.prev.next = newNode;
       this.tempTail.prev = newNode;
    }

    // Add to beginning of queue
    public void appendleft(int value) {
        Node newNode = new Node(value);
        newNode.next = this.tempHead.next;
        newNode.prev = this.tempHead;
        this.tempHead.next.prev = newNode;
        this.tempHead.next = newNode;

    }

    // Remove from end of the queue
    public int pop() {
        if (isEmpty()) return -1;

        Node newLastNode = this.tempTail.prev.prev;
        int val = this.tempTail.prev.value;

        this.tempTail.prev = newLastNode;
        newLastNode.next = tempTail;

        return val;
    }

    // Remove value from beginning of queue
    public int popleft() {

        if (isEmpty()) return -1;
        
        Node newFirstNode = this.tempHead.next.next;
        int val = this.tempHead.next.value;

        newFirstNode.prev = this.tempHead;
        this.tempHead.next = newFirstNode;

        return val;
        
    }
}
