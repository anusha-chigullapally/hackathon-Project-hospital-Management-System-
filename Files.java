package hackathondsa;
import java.io.*;
class Files {
	Patient[] HT;

    public Files(Patient[] HT) {
        this.HT = HT;
    }

    public void save() {
        try {
        	FileWriter fw = new FileWriter("patients.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            for (Patient p : HT) {
                if (p != null) {
                    bw.write(p.id + "," + p.name + "," +
                            p.age + "," + p.disease + "," + p.priority);
                    bw.newLine();
                }
            }
            bw.close();
        } catch (Exception e) {}
    }

    public void load(HospitalSystem h) {
        try {
        	FileReader fr = new FileReader("patients.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;

            while ((line = br.readLine()) != null) {
                String d[] = line.split(",");

                Patient p = new Patient(d[1],
                        Integer.parseInt(d[2]),
                        d[3]);

                p.id = Integer.parseInt(d[0]);
                h.insert(p);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("No previous data");
        }
    }
}
