class MyCircularDeque {
    int front, rear, size;  
    int[] arr;

    public MyCircularDeque(int k) {
        size = k;
        front = -1;
        rear = -1;
        arr = new int[k];
    }

    public boolean insertFront(int value) {
        if (isFull()) return false;
        if (isEmpty()) front = rear = 0;
        else front = (front - 1 + size) % size;
        arr[front] = value;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) return false;
        if (isEmpty()) front = rear = 0;
        else rear = (rear + 1) % size;
        arr[rear] = value;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) return false;
        if (front == rear) front = rear = -1;  
        else front = (front + 1) % size;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) return false;
        if (front == rear) front = rear = -1;   
        else rear = (rear - 1 + size) % size;
        return true;
    }

    public int getFront() {
        if (isEmpty()) return -1;
        return arr[front];
    }

    public int getRear() {
        if (isEmpty()) return -1;
        return arr[rear];
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public boolean isFull() {
        return (rear + 1) % size == front;   
    }
}