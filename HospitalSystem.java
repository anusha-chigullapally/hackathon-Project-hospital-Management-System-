package hackathondsa;

class HospitalSystem {
	
	public Patient HT[] = new Patient[20];
	Files file = new Files(HT);
	
    Queue queue = new Queue();
    Stack stack = new Stack();

    int hash(int id) {
        return id % 20;
    }

    public void insert(Patient p) {
        int index = hash(p.id);

        while (HT[index] != null) {
            index = (index + 1) % 20;
        }

        HT[index] = p;

        queue.addToQueue(p);
        queue.insertPriority(p);
    }

    public void addPatient(String name, int age, String disease) {
        Patient p = new Patient(name, age, disease);
        insert(p);
        file.save();
        System.out.println("Added:");
        p.display();
    }

    public void display() {
        for (Patient p : HT)
            if (p != null) p.display();
    }

    public void processNext() {
        Patient p = queue.removeFromQueue();

        if (p == null) {
            System.out.println("No patients");
            return;
        }

        stack.push(p);
        System.out.println("Processed (FIFO):");
        p.display();
    }

    public void handlePriority() {
        Patient p = queue.removeMaxPriority();

        if (p == null) {
            System.out.println("No patients");
            return;
        }

        stack.push(p);
        System.out.println("Processed (Priority):");
        p.display();
    }

    public void undo() {
        Patient p = stack.pop();

        if (p == null) {
            System.out.println("Nothing to undo");
            return;
        }

        queue.addToQueue(p);
        queue.insertPriority(p);

        System.out.println("Undo successful!");
    }
}
