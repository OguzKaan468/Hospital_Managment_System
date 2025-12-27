public class TreatmentQueue {
    QueueNode front, rear;
    int size;
    TreatmentQueue() {
        front = rear = null;
        size = 0;
    }
    // adding new patient in treatment queue
    void enqueue(TreatmentRequest request) {
        QueueNode newQueueNode = new QueueNode(request);
        if (rear == null) { // first node add
            front = rear = newQueueNode;
        }
        else {
            rear.next = newQueueNode;
            rear = newQueueNode;
        }
        size++;
    }
    // remove first patient in the queue
    public void dequeue() {
        if (front == null){
            System.out.println("empty");
            return;
        }
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
    }
    // finding size of queue
    void size(){
        System.out.println("Size of the queue: " + size );
    }
    //printing a queue
    void printQueue() {
        QueueNode current = front;

        if (current == null) {
            System.out.println("Empty");
            return;
        }
        while (current != null) {
            System.out.print("patient id: "+current.data.patientId
                    +" arrival time: "+current.data.arrivalTime);
            if (current.next != null) {
                System.out.print(" \n");
            }
            current = current.next;
        }
        System.out.println();
    }


}


