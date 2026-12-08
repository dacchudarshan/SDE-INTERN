public interface Driver 
{
    public static void main(String[] args) 
    {
        DEQueueArray dq = new DEQueueArray(5);

        System.out.println("Insert at Rear:");

        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertRear(30);

        dq.display();
        System.out.println();

        System.out.println("Insert at Front:");
        dq.insertFront(5);
        dq.insertFront(2);

        dq.display();
        System.out.println();

        System.out.println("Deleted from front: " + dq.deleteFront());

        dq.display();
        System.out.println();

        System.out.println("Deleted from rear: " + dq.deleteRear());

        dq.display();
        System.out.println();

        System.out.println("Insert at Rear:");
        dq.insertRear(40); 

        dq.display();
        System.out.println();

        System.out.println("Insert at Front:");
        dq.insertFront(1);  

        dq.display();
    }
}
