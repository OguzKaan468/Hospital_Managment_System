public class Main {
    public static void main(String[] args) {
        // Task 1
        System.out.println("Task 1");
        PatientList pl = new PatientList();//creating new linked list
        //adding new patient in list
        pl.addPatient(new Patient(1, "AA AAAA", 2, 20));
        pl.addPatient(new Patient(2, "BB BBBB", 4, 30));
        pl.addPatient(new Patient(3, "CC CCC", 8, 50));
        pl.addPatient(new Patient(4, "DD DDDD", 7, 35));
        pl.addPatient(new Patient(5, "EE EEEE", 3, 40));
        //removing the patient id 2
        pl.removePatient(2);
        //finding patient id 4 in list
        System.out.println("finding patient name from id: "+pl.findPatient(4).name);

        //printing the list
        pl.printList();

        // Task 2
        System.out.println("Task 2");
        TreatmentQueue queue = new TreatmentQueue();//creating the new queue
        //adding 8 new patient in queue
        queue.enqueue(new TreatmentRequest(100,false));
        queue.enqueue(new TreatmentRequest(200,false));
        queue.enqueue(new TreatmentRequest(300,false));
        queue.enqueue(new TreatmentRequest(400,false));
        queue.enqueue(new TreatmentRequest(500,false));
        queue.enqueue(new TreatmentRequest(600,false));
        queue.enqueue(new TreatmentRequest(700,false));
        queue.enqueue(new TreatmentRequest(800,false));
        //removing the three patient in queue
        queue.dequeue();
        queue.dequeue();
        queue.dequeue();
        //printing the size of queue
        queue.size();
        //printing the queue
        queue.printQueue();

        // Task 3
        System.out.println("Task 3");
        DischargeStack stack = new DischargeStack();//creating the new stack
        //adding new patient in stack
        stack.push(new DischargeRecord(111));
        stack.push(new DischargeRecord(222));
        stack.push(new DischargeRecord(333));
        stack.push(new DischargeRecord(444));
        stack.push(new DischargeRecord(555));
        //removing the two patient in stack
        stack.pop();
        stack.pop();
        //printing top element of the stack
        System.out.println("top element of the stack: "+stack.peek().patientId);
        //printing the stack
        stack.printStack();
        // Task 4
        System.out.println("Task 4");
        HospitalSystem hospital = new HospitalSystem();

        // adding 10 patient in the list
        hospital.addPatient(10, "Aaa", 5, 30);
        hospital.addPatient(11, "Bbb", 8, 45);
        hospital.addPatient(12, "Ccc", 2, 25);
        hospital.addPatient(13, "Ddd", 9, 60);
        hospital.addPatient(14, "Eee", 4, 50);
        hospital.addPatient(15, "Fff", 1, 20);
        hospital.addPatient(16, "Ggg", 7, 35);
        hospital.addPatient(17, "Hhh", 3, 40);
        hospital.addPatient(18, "Iıı", 6, 28);
        hospital.addPatient(19, "Kkk", 2, 22);
        //Sort patients by severity
        hospital.sortPatients();
        //5 normal and 3 priority requests
        hospital.addTreatmentRequest(10, false);
        hospital.addTreatmentRequest(11, true);// URGENT
        hospital.addTreatmentRequest(12, false);
        hospital.addTreatmentRequest(13, true);// URGENT
        hospital.addTreatmentRequest(14, false);
        hospital.addTreatmentRequest(15, false);
        hospital.addTreatmentRequest(16, true);// URGENT
        hospital.addTreatmentRequest(17, false);
        //Discharge 2 records
        hospital.addDischargeRecord(18);
        hospital.addDischargeRecord(19);

        // Process 4 Treatment Requests
        System.out.println("\n Processing 4 Requests ");
        hospital.processNextTreatment();
        hospital.processNextTreatment();
        hospital.processNextTreatment();
        hospital.processNextTreatment();

        // 5. Print all system
        hospital.printSystemState();
    }
}