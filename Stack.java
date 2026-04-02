package hackathondsa;

class Stack {
	Patient arr[] = new Patient[20];
    int top = -1;

    public void push(Patient p) {
        arr[++top] = p;
    }

    public Patient pop() {
        if (top == -1) return null;
        return arr[top--];
    }
}
