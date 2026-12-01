class Node
{
    int data;
    Node next;

    Node(int data)
    {
        this.data = data;
        next = null;
    }
}

public class stackLL
{
    Node top;

    stackLL()
    {
        top = null; // no node is created yet
    }

    //push operation 
    public void push(int value)
    {
        Node newNode = new Node(value); // create a new node that should be inserted 
        
        newNode.next = top; // its holding heads address
        top = newNode; // head is now pointing to the new node (head->40->30->20->10->null)

        System.out.println(value + " pushed");
    }

    //pop operation
    public int pop()
    {
        if(top == null)
        {
            System.out.print("stack is empty");
            return -1;
        }

        int value = top.data; // store the value of the top node
        top = top.next; //this deletes first value 
        System.out.println(value + " popped");
        return value; //temporary we have stored value in value variable which as deleted
    }

    //peek(top element) operation
    public int peek()
    {
        if(isEmpty()) //is stack is empty
        {
            System.out.print("stack is empty");
            return -1;
        }

        return top.data; // 30 is here bcz 40 was deleted 
    }

    //peek at position
    //position starts from 1(Top == position 1)
    public int peek(int position)
    {
        if(position <= 0)
        {
            System.out.println("position should be greater than 0");
            return -1;
        }

        Node temp = top; 
        int count = 1; //counting the position of the node
       
        while(temp != null && count < position) //traverse the stack
        {
            temp = temp.next; //move to next node
            count++; //increment the position
        }
        
        if(temp == null)
        {
            System.out.println("position is out of bounds");
            return -1;
        }

        return temp.data; 
    }

    //isEmpty operation
    public boolean isEmpty()
    {
        return top == null; //if top is null then stack is empty
    }

    //display operation
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return;
        }

        System.out.print("Top: ");
        Node temp = top;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    //isFull operation
    //In linked list implementation, stack is never full unless system memory is exhausted
    //So we can return false for isFull operation
}

//leecode question
// 1-> 20
// 2 ->1047 push pop char
// 3-> 844 
// 4-> 682 
// 5-> 232 
// 6 -> 2390 
// 7 -> 155 
// 8 -> 71 
// 9 -> 225