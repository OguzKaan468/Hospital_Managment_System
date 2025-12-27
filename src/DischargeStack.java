public class DischargeStack {
    StackNode head;
    int size;

    public DischargeStack() {
        head = null;
        size = 0;
    }

    // adding new element in stack
    public void push(DischargeRecord record) {
        StackNode newNode = new StackNode(record);
        newNode.next = head; // The new node points to the old top
        if (head != null) {                        //update the head because new element added
            head.prev = newNode;
        }
        head = newNode;
        size++;
    }
    // remove last patient in the stack
    void pop() {
        if (size == 0) {
            System.out.println("Empty");
            return ;
        }
        head = head.next;
        if (head != null) {
            head.prev = null;   // delete the connection to delete the node
            size--;
        }
    }
    // finding top element of the stack
    public DischargeRecord peek() {
        if (head == null) {
            System.out.println("Stack is empty.");
            return null;
        }
        else{
            return head.data;
        }
    }
    // print the stack
    public void printStack() {
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        StackNode current = head;
        while (current != null) {
            System.out.println("patient id: "+current.data.patientId
                    +"  Discharge time:"+current.data.dischargeTime);
            current = current.next;
        }
    }
}