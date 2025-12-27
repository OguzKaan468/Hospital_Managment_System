import java.util.HashMap;// for use hashmap implements

class HospitalSystem {
    PatientList listPatients;
    PriorityTreatmentQueue waitingQueue;
    DischargeStack processedStack;
    HashMap<Integer,Patient> patientLookup;

    public HospitalSystem() {
        listPatients = new PatientList();
        waitingQueue = new PriorityTreatmentQueue();
        processedStack = new DischargeStack();

        // set size 100
        patientLookup = new HashMap<>(100);
    }

    // adding patient in the list
    public void addPatient(int id, String name, int severity, int age) {
        Patient p = new Patient(id, name, severity, age);
        listPatients.addPatient(p);

        patientLookup.put(id, p);
    }
// adding patient to the treatment request queue
    public void addTreatmentRequest(int id, boolean isPriority) {
        // Use our manual lookup method
        if (!patientLookup.containsKey(id)) {
            System.out.println( id + " not found.");
            return;
        }
        waitingQueue.enqueue(new TreatmentRequest(id, isPriority));
    }

    public void processNextTreatment() {
        TreatmentRequest req = waitingQueue.dequeue();
        if (req != null) {
            // Retrieve details from Hash Table for display
            Patient p = patientLookup.get(req.patientId);
            System.out.println("Processing: " + p.name + " (" + req + ")");

            processedStack.push(new DischargeRecord(req.patientId));
        } else {
            System.out.println("No patients are waiting");
        }
    }

    public void sortPatients() {
        listPatients.sortBySeverity();
    }
    // discharge patient for who finished their treatment
    public void addDischargeRecord(int id) {
        processedStack.push(new DischargeRecord(id));
        System.out.println("Patient " + id + " discharged");
    }


    public void printSystemState() {
        System.out.println(" Hospital System ");
        System.out.println(" All patients ");
        listPatients.printList();
        System.out.println(" Waiting patients ");
        waitingQueue.printQueue();
        System.out.println(" Discharged patients ");
        processedStack.printStack();
    }
}