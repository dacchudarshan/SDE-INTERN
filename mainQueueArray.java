public class mainQueueArray 
{
    public static void main(String[] args)
    {
        //creating object
        queueArray queue = new queueArray(5);
        System.out.println("-------------");
        System.out.println("1. Initially");
        System.out.println("-------------");

        queue.display();
        System.out.println();

        System.out.println("-------------");
        System.out.println("2. Display");
        System.out.println("-------------");

        queue.display();
        System.out.println();

        //enqueue
        System.out.println("-------------");
        System.out.println("3. Enqueue");
        System.out.println("-------------");
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);  
        queue.enqueue(50);
        queue.enqueue(60); //queue is full

        queue.display();
        System.out.println();

        //dequeue
        System.out.println("-------------");
        System.out.println("4. Dequeue");
        System.out.println("-------------");

        System.out.println(queue.dequeue() + ": Value deleted darshu");
        System.out.println(queue.dequeue() + ": Value deleted darshu");

        queue.display();
        System.out.println();

        //first
        System.out.println("-------------");
        System.out.println("5. First");
        System.out.println("-------------");

        System.out.println(queue.first() + ": First value darshu");
        queue.display();
        System.out.println();

        //last
        System.out.println("-------------");
        System.out.println("6. Last");
        System.out.println("-------------");

        System.out.println(queue.last() + ": Last value darshu");
        queue.display();
        System.out.println();

        //isempty
        System.out.println("-------------");
        System.out.println("7. IsEmpty");
        System.out.println("-------------");

        System.out.println(queue.isEmpty() + ": Is queue empty darshu");
        queue.display();
        System.out.println();

        //isfull
        System.out.println("-------------");
        System.out.println("8. IsFull");
        System.out.println("-------------");

        System.out.println(queue.isfull() + ": Is queue full darshu");
        queue.display();
        System.out.println();

    }

}
