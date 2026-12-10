class MyCircularQueue {
    private int[] arr;
    private int k;
    private int front;
    private int rear;
    public MyCircularQueue(int k) {
        this.k = k;
         rear  = -1;
        front = -1;
        arr = new int[k];
    } 
    public boolean enQueue(int value) {
        if(isFull()){
            return false;
        }
       if(front == -1){
        front = 0;
       }
       rear  = (rear +1) % k ;
       arr[rear] = value; 
       return true;   
    }
    public boolean deQueue() {
        if(isEmpty()){
            return false;
        }
        if(rear == front){
            rear = front = -1;
        } else{
            front = (front + 1) % k;
        }
        return true;
        }  
    
    public int Front() {
        if(isEmpty()){
            return -1;
        }
        return arr[front];  
    }
    public int Rear() {
        if(isEmpty()){
            return -1;
        }
        return arr[rear]; 
    }
    public boolean isEmpty() {
        return front == -1; 
    }
    public boolean isFull() {
        return (rear + 1)% k == front;  
    }
}
