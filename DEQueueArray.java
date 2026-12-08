public class DEQueueArray 
{
    //step 1 : declare variables - blueprint
    int front;
    int rear;
    int size;
    int[] deque; //many things

    //step 2 : create constructor 
    public DEQueueArray(int size) 
    {
        this.size= size;
        deque= new int[size];
        //intially queue is empty
        front= -1;
        rear= -1; 
    }

    //insert from front
    public void insertFront(int value)
    {
        //step 1: check overflow condition
        if((front == 0 && rear == size-1) || (front == rear+1))
        {
            System.out.println("DEQueue overflow");
            return;
        }
    
        //step 2: check if queue is empty
        if(front == -1) 
        {
            front= rear = 0;
        }

        //step 3: circular movement
        else if(front == 0) 
        {
            front = size - 1;
        }

        //step 4: move front backwards
        else 
        {
            front--;
        }

        //step 5: insert element at front
        deque[front] = value;
    }
    
    //insert from rear
    public void insertRear(int value)
    {
        //step 1: check overflow condition
        if((front == 0 && rear == size-1) || (front == rear+1))
        {
            System.out.println("DEQueue overflow");
            return; 
        }

        //step 2: check if queue is empty
        if(front == -1) 
        {
            front = rear = 0;   
        }

        //step 3: circular movement
        else if(rear == size-1) 
        {
            rear = 0; 
        }

        //step 4: move rear forward
        else 
        {
            rear++;
        }

        //step 5: insert element at rear
        deque[rear] = value;
    }

    //delete from front
    public int deleteFront()
    {
        //step 1: check underflow condition
        if(front == -1)
        {
            System.out.println("DEQueue underflow");
            return -1;
        }

        int value = deque[front];

        //step 2: store the value to be deleted
        if(front == rear)
        {
            front = rear = -1;
        }

        //step 3: circular movement
        else if(front == size - 1)
        {
            front = 0;
        }

        //step 4: move front forward
        else
        {
            front++;
        }
        return value;
    }

    //delete from rear
    public int deleteRear()
    {
        //step 1: check underflow condition
        if(front == -1)
        {
            System.out.println("DEQueue underflow");
            return -1;
        }

        int value = deque[rear];

        //step 2: store the value to be deleted (single element)
        if(front == rear)
        {
            front = rear = -1;
        }

        //step 3: circular movement
        else if(rear == 0)
        {
            rear = size - 1;
        }
        
        //step 4: move rear backwards
        else
        {
            rear--;
        }
        return value;
    }

    //display the elements of the deque
    public void display()
    {
        //check if deque is empty
        if(front == -1)
        {
            System.out.println("DEQueue is empty");
            return;
        }

        System.out.print("Elements in the DEQueue are: ");

        int i = front;
        while (true)
        {
            System.out.print(deque[i] + " ");
        
            if (i == rear)
            {
                break;
            }
            i = (i + 1) % size; //circular movement
        }
        System.out.println();
    }
}
