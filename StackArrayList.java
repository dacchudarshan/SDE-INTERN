//implemantation stack using array list
import java.util.ArrayList;

class MyStack
{
    ArrayList<Integer> stack = new ArrayList<>();

    void push(int value)
    {
        stack.add(value);
    }

    int pop()
    {
        if (stack.isEmpty())
            return -1;

        return stack.remove(stack.size() - 1);
    }

    int peek()
    {
        if (stack.isEmpty())
            return -1;

        return stack.get(stack.size() - 1);
    }

    boolean isEmpty()
    {
        return stack.isEmpty();
    }

    void display()
    {
        System.out.println(stack);
    }
}

public class StackArrayList
{
    public static void main(String[] args)
    {
        MyStack s = new MyStack();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.display();

        System.out.println("Peek: " + s.peek());
        System.out.println("Pop: " + s.pop());

        s.display();
    }
}