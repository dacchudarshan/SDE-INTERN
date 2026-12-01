public class stringBuilderBuffer 
{
    //1, append()--> add text at the end
    public static void demoappend()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.append("Programming");
        System.out.println(sb); //Java Programming
    }

    //2, insert()--> insert text at a specific index
    public static void demoinsert()
    {
        StringBuilder sb = new StringBuilder("Jva");
        sb.insert(1, " a");
        System.out.println(sb); //Java
    }   

    //3, delete() --> delete char from begin to end-1
    public static void demodelete()
    {
        StringBuilder sb = new StringBuilder("Java Programming");
        sb.delete(4, 16);
        System.out.println(sb); //Java
    }   

    //5, replace() --> replace char
    public static void demoreplace()
    {
        StringBuilder sb = new StringBuilder("Java Programming");
        sb.replace(0, 4, "Python");
        System.out.println(sb); //Python Programming
    }

    //6, reverse() --> reverse the string
    public static void demoreverse()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.reverse();
        System.out.println(sb); //avaJ
    }

    //7, capacity() --> return the current capacity
    public static void democapacity()
    {
        StringBuilder sb = new StringBuilder("Java");
        System.out.println("capacity: " + sb.capacity()); //capacity: 20
    }

    //8,ensureCapacity() --> increase the capacity
    public static void demoensureCapacity()
    {
        StringBuilder sb = new StringBuilder();
        sb.ensureCapacity(50);
        System.out.println("Ensure Capacity: " + sb.capacity()); //capacity: 50
    }

    //9,setCharAt() --> set char at a specific index
    public static void demosetCharAt()
    {
        StringBuilder sb = new StringBuilder("Java");
        sb.setCharAt(0, 'K');
        System.out.println(sb); //Kava
    }

    //10, setLength() --> set the length of the string
    public static void demosetLength()
    {
        StringBuilder sb = new StringBuilder("programming");
        sb.setLength(7);
        System.out.println(sb); //program
    }

    //11,substring() --> return substring from begin to end-1
    //12,toString() --> convert StringBuilder to String
    
    //Methods for string buffer
    //1, append()--> add text at the end
    //2, reverse()--> reverse the string
    
    public static void main(String[] args) 
    {
        System.out.println("1, append() -- add text at the end");
        demoappend();
        System.out.println();

        System.out.println("2, insert() -- insert text at a specific index");
        demoinsert();
        System.out.println();

        System.out.println("3, delete() -- delete char from begin to end-1");
        demodelete();
        System.out.println();

        System.out.println("5, replace() -- replace char at a specific index");
        demoreplace();
        System.out.println();

        System.out.println("6, reverse() -- reverse the string");
        demoreverse();
        System.out.println();

        System.out.println("7, capacity() -- return the current capacity");
        democapacity();
        System.out.println();

        System.out.println("8, ensureCapacity() -- increase the capacity");
        demoensureCapacity();
        System.out.println();

        System.out.println("9, setCharAt() -- set char at a specific index");
        demosetCharAt();
        System.out.println();

        System.out.println("10, setLength() -- set the length of the string");
        demosetLength();
        System.out.println();
    }
}
