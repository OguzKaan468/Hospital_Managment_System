public class PatientList {
    Node head;

    public PatientList() {
        this.head = null;
    }
    // adding new patient in the list
    public void addPatient(Patient p) {
        Node newNode = new Node(p);
        if (head == null) {
            //if list is null creating a new node
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null)
            temp = temp.next;
        temp.next = newNode;
    }
    // remove patient in the list
    public void removePatient(int id) {
        if (head == null) {
            System.out.println("List is empty" + id + "can not remove");
            return;
        }
        if (head.data.id == id) {
            System.out.println(id + "Removed");
            head = head.next;
            return;
        }
        Node current = head;
        while (current.next != null && current.next.data.id != id) {
            current = current.next;
        }
        if (current.next == null) {
            System.out.println(id + " not found.");
        } else {
            System.out.println("id number "+ id +" Removed the patient list");
            current.next = current.next.next;
        }
    }
    // finding a patient in the list
    public Patient findPatient(int id){
        Node current = head;
        while (current != null) {
            if (current.data.id == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    // print method for the list
    public void printList() {
        System.out.println("Current Patient List");
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println("name: "+current.data.name+" id: "+current.data.id
                    +" severity: " +current.data.severity
                    +" age: "+current.data.age);
            current = current.next;
        }
    }
    public void sortBySeverity() {
        if (head == null || head.next == null) {
            return;
        }
        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current.next != null) {
                if (current.data.severity < current.next.data.severity) {
                    // Swap data
                    Patient temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
        System.out.println(" Patient List sorted by Severity ");
    }
}
