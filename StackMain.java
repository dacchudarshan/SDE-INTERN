public class StackMain 
{
    public static void main(String[] args)
    {
        //create stack object
        Stack stack = new Stack(5);

        System.out.println("Is stack empty?: " + stack.isEmpty()); 

        System.err.println();
        
        stack.push(10); 
        stack.push(20); 
        stack.push(30); 
        stack.push(40);
        stack.push(50); 

        System.out.println();

        stack.display();

        System.out.println();

        System.out.println("top element of stack: " + stack.StackTop()); //get the top element of stack

        System.out.println();

        System.out.println("elements popped pos 1: " + stack.peek(1));
        System.out.println("elements popped pos 2: " + stack.peek(2));
        System.out.println("elements popped pos 3: " + stack.peek(3));
        System.out.println("elements popped pos 4: " + stack.peek(4));
        System.out.println("elements popped pos 5: " + stack.peek(5));
    
        System.out.println();

        System.out.println("deleted Stack: " + stack.pop());
        System.out.println("deleted Stack: " + stack.pop());

        System.err.println();

        System.out.println("Is stack empty?: " + stack.isEmpty()); 
        System.out.println("Is stack full? : " + stack.isFull()); 

    }
}
