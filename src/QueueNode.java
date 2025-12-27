//Queue Node
public class QueueNode {
    TreatmentRequest data;
    QueueNode next;

    public QueueNode(TreatmentRequest data) {
        this.data = data;
        this.next = null;
    }
}
