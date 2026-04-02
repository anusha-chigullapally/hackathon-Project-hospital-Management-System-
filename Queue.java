package hackathondsa;

class Queue {

    Patient queue[] = new Patient[20];
    int front = 0, rear = -1;

    public void addToQueue(Patient p) {
        queue[++rear] = p;
    }

    public Patient removeFromQueue() {
        if (front > rear) return null;
        return queue[front++];
    }


    Patient heap[] = new Patient[20];
    int size = 0;

    public void insertPriority(Patient p) {
        heap[size] = p;
        int i = size;
        size++;

        while (i > 0 && heap[(i - 1) / 2].priority < heap[i].priority) {
            Patient temp = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = temp;
            i = (i - 1) / 2;
        }
    }

    public Patient removeMaxPriority() {
        if (size == 0) return null;

        Patient max = heap[0];
        heap[0] = heap[size - 1];
        size--;

        int i = 0;

        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;

            if (left < size && heap[left].priority > heap[largest].priority)
                largest = left;

            if (right < size && heap[right].priority > heap[largest].priority)
                largest = right;

            if (largest != i) {
                Patient temp = heap[i];
                heap[i] = heap[largest];
                heap[largest] = temp;
                i = largest;
            } else break;
        }

        return max;
    }


    public void handlePriority(Stack stack) {

        Patient p = removeMaxPriority();

        if (p == null) {
            System.out.println("No patients");
            return;
        }

        stack.push(p);

        System.out.println("Priority Patient Processed:");
        p.display();
    }
}
