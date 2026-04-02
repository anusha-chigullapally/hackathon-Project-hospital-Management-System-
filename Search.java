package hackathondsa;

class Search {
	Patient[] HT;

    public Search(Patient[] HT) {
        this.HT = HT;
    }

    public void searchByName(String name) {
        for (Patient p : HT) {
            if (p != null && p.name.equalsIgnoreCase(name)) {
                p.display();
                return;
            }
        }
        System.out.println("Not found");
    }

    public Patient searchByID(int id) {
        Patient temp[] = HT;

        int low = 0, high = temp.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (temp[mid] != null && temp[mid].id == id)
                return temp[mid];

            low++;
        }
        return null;
    }
}
