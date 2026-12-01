public class queueArray 
{
    int size;
    int front;
    int rear; 
    int[] queue;

    queueArray(int size)
    {
        this.size = size;
        front = -1;
        rear = -1;
        queue = new int[size];
    } 
    //enqueue opertion
    public void enqueue(int value)
    {
        if(isfull()) //if rear is at last position then queue is full
        {
            System.out.println("queue is full darshu");
            return; //if queue is full then return
        }
        rear++; //increment rear position
        queue[rear] = value; 
        System.out.println( value + ": Value inserted darshu"); //insert value at rear position 
    }

        //deque opertion
        public int dequeue()
        {
            if(isEmpty()) //if front is at last position then queue is empty
            {
                System.out.println("queue is empty darshu");
                return -1; //if queue is empty then return -1
            }
            front++; //increment front position 
            return queue[front]; //return deleted value
        }

        //isempty opertion
        public boolean isEmpty()
        {
            return front == rear; //if front is equal to rear then queue is empty
        }

        //isfull opertion
        public boolean isfull()
        {
            return rear == size -1; //if rear is eual to size -1 then queue is full
        }

        //first opertion
        public int first()
        {
            if(isEmpty()) //if front is at last position then queue is empty
            {
                System.out.println("queue is empty darshu");
                return -1; //if queue is empty then return -1
            }
            return queue[front + 1]; //return first value
        }

        //last opertion
        public int last()
        {
            if(isEmpty())//if front is at last position then queue is empty
            {
                System.out.println("queue is empty darshu");
                return -1; //if queue is empty then return -1
            } 
            return queue[rear]; //return last value
        }

        //display opertion 
        public void display()
        {
            if(isEmpty()) //check if queue is empty
            {
                System.out.println("queue is empty darshu");
                return;
            }
            System.out.println("queue: ");
            
            for(int i = front + 1; i <= rear; i++)
            {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }

}
