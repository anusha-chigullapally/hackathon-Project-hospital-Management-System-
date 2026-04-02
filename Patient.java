package hackathondsa;

class Patient {
    int id;
    String name;
    int age;
    String disease;
    int priority;
    long startTime = System.nanoTime();
    long stopTime = System.nanoTime();
    long time;

    Patient(String name, int age, String disease) {
        this.name = name;
        this.age = age;
        this.disease = disease;

        this.id = 100 + (int)(Math.random() * 100);
        this.priority = setPriority(disease);
        this.time = stopTime - startTime;
    }

    int setPriority(String d) {
        if (d.equalsIgnoreCase("heart")) return 10;
        if (d.equalsIgnoreCase("accident")) return 9;
        if (d.equalsIgnoreCase("fever")) return 5;
        return 2;
    }

    void display() {
        System.out.println("Patient ID: "+ id + " | Patient Name: " + name + " | Patient Age: " + age +
                " | Patient Disease: " + disease + " | Priority: " + priority +
                " | Admission Time: " + time);
    }
}