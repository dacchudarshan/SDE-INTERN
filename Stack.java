public class Stack 
{
    //create stack object
    int size;
    int top;
    int[] stack;

    //Stack constructor
    Stack(int size)
    {
        this.size = size; //initialize size of stack (current stack size)
        top = -1; //initialize top to -1
        stack = new int[size];//create stack array of given size
    }

    //is stack empty
    boolean isEmpty()
    {
        return (top == -1); //if top is -1--> stack is empty
    }

    //is stack full
    boolean isFull()
    {
        return (top == size - 1); //if top is equal to size-1 --> stack is full
    }

    //push() element to stack
    void push(int value)
    {
        if (isFull()) //check if stack is full
        {
            System.out.println("Stack is full. Cannot push " + value);    
            return;
        }
        stack[++top] = value; //increment top and add value to stack
        System.out.println("Inserted " + value + " to stack");
    }

    //pop() element from stack
    int pop()
    {
        if (isEmpty()) //check if stack is empty
        {
            System.out.println("Stack is empty. Cannot pop element");
            return -1; //return an invalid value to indicate error
        }
        int value = stack[top--]; //get the top value and decrement top
        System.out.println("Popped " + value + " from stack");
        return value; //return the popped value
    }
    
    //StackTop() from stack
    int StackTop()
    {
        if (isEmpty()) //check if stack is empty
        {
            System.out.println("Stack is empty. No top element");
            return -1; //return an invalid value
        }
        return stack[top]; //return the top value 
    }

    //peek() from stack
    int peek(int position)
    {
        int index = top - position+1; //calculate the index of the element to check

        if (index < 0 || index > top) //check if position is valid
        {
            System.out.println("Invalid position. Cannot peek");
            return -1; //return an invalid value
        }
        return stack[index]; //return the element at the calculated index
    }

    //display() stack elements
    void display()
    {
        if (isEmpty())
        {
            System.out.println("Stack is empty. No elements to display");
            return;
        }
        System.out.println("\nStack elements is: ");
        for (int i = top; i >= 0; i--)
        {
            System.out.println(stack[i] + " ");
        }
    }
} 
