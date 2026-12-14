/**
 * Your Name:        İrem Yılmaz
 * Your Student ID:  240444011
 */

public class BoardingStack {

    //it is private because only the stack itself should be able to create and link nodes
    private class RecordNode {
        //The data carried by the node
        BoardingRecord record;
        //Reference pointing to the next node
        RecordNode next;

        //It creates a node that is not linked to anything
        public RecordNode(BoardingRecord record) {
            this.record = record;
            this.next = null;
        }
    }

    //It is private because of that nodes can only be added or removed through push or pop
    private RecordNode top;
    //It is the number of records currently in the stack
    private int size;

    //It creates an empty stack
    public BoardingStack() {
        top = null;
        size = 0;
    }

    //It adds a record to the top of the stack
    public void push(BoardingRecord record) {
        RecordNode newNode = new RecordNode(record);

        //The new node points to theold top, then becomes the new top
        newNode.next = top;
        top = newNode;

        size++;
    }

    //It removes and returns the record on top
    public BoardingRecord pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }

        //The record is removed from the top due to LIFO
        BoardingRecord removed = top.record;

        //The node below becomes the new top
        top = top.next;

        size--;

        return removed;
    }

    //It returns the record on top without removing it
    public BoardingRecord peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return null;
        }
        return top.record;
    }

    //It prints all records from top to bottom and it does not remove anything
    public void printStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }

        RecordNode current = top;

        //It traverses from the top node down to the bottom node 
        while (current != null) {
            System.out.println(current.record);
            current = current.next;
        }
    }

    //It returns the number of records in the stack
    public int size() {
        return size;
    }

    //It returns true if the stack has no elements
    public boolean isEmpty() {
        return top == null;
    }
}
