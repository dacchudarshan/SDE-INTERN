//queue using linked list
//insertion : rear
//deletion  : front
//FIFO : first in first out
//time complexity:
//enqueue : O(1)
//dequeue : O(1)
//peek : O(1)
//display : O(n)
//isEmpty : O(1)
//space complexity : one node uses O(1) space there for totale space used o(n)
//---------------------------------------------------------------------------------------------------------
public class QueueLL 
{
    //initially queue has no nodes
    //hence , front= null, and rear= null
    //front points to 1st node
    //rear points to last node
    Node front; //pointer to the front node
    Node rear; //pointer to the rear node

   QueueLL()
    {
        front= null;
        rear= null;
    }

    public boolean isEmpty()
    {
        return front == null;
    }

    //enqueue operation
    public void enqueue(int value)
    {
        //step 1: create a new node
        Node newNode= new Node(value);

        //step 2: check if queue is empty
        if(isEmpty())
        {
            front= newNode;
            rear= newNode;
        }

        //step 3: if queue alrady has some nodes
        else
        {
            rear.next= newNode; //connect the last node to the new node
            rear= newNode; //move rear
        }

        System.out.println(value + " Inserted");
    }

    //dequeue operation
    public int dequeue()
    {
        //step 1: check if queue is empty
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;    
        }

        //step 2: store deleted value
        int value= front.data; 

        //step 3: move front
        front= front.next; 

        //step 4: check if queue becomes empty,rear also should be updated to null
        if(front == null)
        {
            rear= null; //update rear to null
        }

        //return deleted value
        return value;
    }

    //peek operation->front()
    public int peek()
    {
        //step 1: check if queue is empty
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;    
        }

        //step 2: return front value
        return front.data;
    }
    //display operation
    public void display()
    {
        //step 1: check if queue is empty
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        Node temp= front; //start from front node
        System.out.print("Queue elements: ");

        //step 2: traverse the queue and print each node's data
        while(temp != null)
        {
            System.out.print(temp.data);
            System.out.print("-->"); 
            temp= temp.next; //move to next node  
        }
        System.out.println(); //print a new line
    }
} 

