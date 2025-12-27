public class PriorityTreatmentQueue {
    QueueNode urgfront, urgrear;
    QueueNode norfront, norrear;
    int urgsize;
    int norsize;
    PriorityTreatmentQueue(){
        urgfront = urgrear = norfront = norrear = null;
        urgsize = norsize = 0;
    }

    void enqueue(TreatmentRequest req) {
        QueueNode newQueueNode = new QueueNode(req);
        if (req.priority) {
            // add urgent queue
            if (urgfront == null) {
                urgfront = urgrear = newQueueNode;
            }
            else {
                urgrear.next = newQueueNode;
                urgrear = newQueueNode;
            }
            urgsize++;
        }
        else {
            // Add to Normal Queue
            if (norrear == null) {
                norfront = norrear = newQueueNode;
            }
            else {
                norrear.next = newQueueNode;
                norrear = newQueueNode;
            }
            norsize++;
        }
    }

    public TreatmentRequest dequeue() {
        // urgent queue check first
        if (urgfront != null) {
            TreatmentRequest data = urgfront.data;
            urgfront = urgfront.next;
            if (urgfront == null) urgrear = null;
            urgsize--;
            return data;
        }
        // If urgent is empty check normal queue
        if (norfront != null) {
            TreatmentRequest data = norfront.data;
            norfront = norfront.next;
            if (norfront == null) norrear = null;
            norsize--;
            return data;
        }
        return null; // Both empty
    }
    // printing queue urgent and normal queue diffirent
    public void printQueue() {
        System.out.println(" Urgent Queue ");
        printSubQueue(urgfront);
        System.out.println(" Normal Queue ");
        printSubQueue(norfront);
    }

    private void printSubQueue(QueueNode head) {
        if (head == null) System.out.println(" Empty ");
        while (head != null) {
            System.out.println(head.data.patientId);
            head = head.next;
        }
    }
}
