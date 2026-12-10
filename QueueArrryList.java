//implemantation queue using array list
import java.util.ArrayList;
public class QueueArrryList 
{
    private ArrayList<Integer> list;

    public QueueArrryList() 
    {
        list = new ArrayList<>();
    }

    public void enqueue(int value) 
    {
        list.add(value);
    }

    public int dequeue() 
    {
        if (list.isEmpty()) 
            {
            throw new RuntimeException("Queue is empty");
            }
        return list.remove(0);
    }

    public int peek() 
    {
        if (list.isEmpty()) 
            {
            throw new RuntimeException("Queue is empty");
        }
        return list.get(0);
    }

    public boolean isEmpty() 
    {
        return list.isEmpty();
    }
}
