package hackathondsa;

class Sort {
	Patient[] HT;

    public Sort(Patient[] HT) {
        this.HT = HT;
    }

    Patient[] getValidPatients() {
        Patient temp[] = new Patient[20];
        int k = 0;

        for (Patient p : HT) {
            if (p != null) {
                temp[k++] = p;
            }
        }

        return temp;
    }

    public void sortByID() {

        Patient temp[] = getValidPatients();
        int n = count(temp);

        quickSort(temp, 0, n - 1);

        display(temp, n);
    }

    void quickSort(Patient arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    int partition(Patient arr[], int low, int high) {
        Patient pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].id < pivot.id) {
                i++;
                Patient t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
            }
        }

        Patient t = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = t;

        return i + 1;
    }

    public void sortByAge() {

        Patient temp[] = getValidPatients();
        int n = count(temp);

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (temp[j].age > temp[j + 1].age) {
                    Patient t = temp[j];
                    temp[j] = temp[j + 1];
                    temp[j + 1] = t;
                }
            }
        }

        display(temp, n);
    }

    public void sortByTime() {

        Patient temp[] = getValidPatients();
        int n = count(temp);

        for (int i = 1; i < n; i++) {
            Patient key = temp[i];
            int j = i - 1;

            while (j >= 0 && temp[j].time > key.time) {
                temp[j + 1] = temp[j];
                j--;
            }
            temp[j + 1] = key;
        }

        display(temp, n);
    }

    int count(Patient[] arr) {
        int c = 0;
        for (Patient p : arr)
            if (p != null) c++;
        return c;
    }

    void display(Patient[] arr, int n) {
        for (int i = 0; i < n; i++) {
            arr[i].display();
        }
    }
}
