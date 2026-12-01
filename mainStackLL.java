public class mainStackLL 
{
    public static void main(String[] args) 
    {
        Stack stack = new Stack(5); //create a stack object
        
        stack.display();

        System.out.println();

        stack.push(10);
        stack.push(20); 
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.err.println();

        System.out.println("Top element is: " + stack.peek(4));

        System.out.println("peek by pos1: " + stack.peek(1));
        System.out.println("peek by pos2: " + stack.peek(2));
        System.out.println("peek by pos3: " + stack.peek(3));
        System.out.println("peek by pos4: " + stack.peek(4));
        System.out.println("peek by pos5: " + stack.peek(5));
        System.out.println("peek by pos6: " + stack.peek(6));

        System.out.println("\n-----------");
        System.out.println("pop operation");
        System.out.println("popped from stack: " + stack.pop());

        System.out.println();

        stack.display();

        System.out.println("\n-----------");
        System.out.println("after pop operation");

        System.out.println("peek of stack: " + stack.peek(1));
        stack.display();

        System.err.println("\n-----------");
        System.out.println("pop operation");
        
        //is empty check
        System.out.println("popped from stack: " + stack.pop());
        System.out.println("popped from stack: " + stack.pop());
        System.out.println("popped from stack: " + stack.pop());
        System.out.println("popped from stack: " + stack.pop());
        System.out.println("popped from stack: " + stack.pop());
        System.out.println("popped from stack: " + stack.pop());

        System.out.println("\n-----------");
        System.out.println("is stack empty: " + stack.isEmpty());

        System.err.println();
        
        

        
    }
}
