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
    public static void demosubstring()
    {
        StringBuilder sb = new StringBuilder("programming");
        System.out.println(sb.substring(0, 7)); //program
    }
    //12,toString() --> convert StringBuilder to String
    public static void demotoString()
    {
        StringBuilder sb = new StringBuilder("java programming");
        String str = sb.toString();
        System.out.println(str); //java programming
    }
    //Methods for string buffer
    //13, append()--> add text at the end
    public static void demoappendBuffer()
    {
        StringBuffer sb = new StringBuffer("Java");
        sb.append("Programming");
        System.out.println(sb); //Java Programming
    }
    //14, reverse()--> reverse the string
    public static void demoreverseBuffer()
    {
        StringBuffer sb = new StringBuffer("Java");
        sb.reverse();
        System.out.println(sb); //avaJ
    }
    
    //home work questions
    //1, exact username and emil id validation
    public static void demoexactusernameandemailidvalidation()
    {
        String username = "user123";
        String email = "user123@example.com";
        // Validation logic would go here
        boolean isValidUsername = false;
        boolean isValidEmail = false;

    }   
    //2, check whether given string binaray or hexadecimal
    public static void demobinaryorhexadecimal()
    {
        String binary = "101010";
        String hexadecimal = "1A3F";
        // Validation logic would go here
        boolean isBinary = false;
        boolean isHexadecimal = false;
    }
    //3, check whether given string is in date fromat {input = 01/12/2000, output = true}
    public static void demodateformat()
    {
        String date = "01/12/2000";
        // Validation logic would go here
        boolean isValidDate = false;
    }

    //4, remove all special character
    public static void demoremovespecialcharacter()
    {
        String str = "Hello@World#2024!";
        String cleanedStr = str.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println(cleanedStr); //HelloWorld2024
    }

    //5, remove extra spaces
    public static void demoremoveextraspaces()
    {
        String str = "  Hello World  ";
        str = str.trim();
        System.out.println(str); //Hello World
    }

    //6, count words in a string
    public static void democountwords()
    {
        String str = "Hello World";
        String[] words = str.split("\\s+");
        System.out.println("Number of words: " + words.length); //Number of words: 2
    }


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

        System.out.println("11, substring() -- return substring from begin to end-1");
        demosubstring();
        System.out.println();

        System.out.println("12, toString() -- convert StringBuilder to String");
        demotoString();
        System.out.println();

        System.out.println("13, append() -- add text at the end");
        demoappendBuffer();
        System.out.println();

        System.out.println("14, reverse() -- reverse the string");
        demoreverseBuffer();  
        System.out.println();
        
        System.out.println("home work questions");
        System.out.println("1, exact username and email id validation");
        demoexactusernameandemailidvalidation();
        System.out.println();

        System.out.println("2, check whether given string binary or hexadecimal");
        demobinaryorhexadecimal();
        System.out.println();

        System.out.println("3, check whether given string is in date format");
        demodateformat();
        System.out.println();

        System.out.println("4, remove all special characters");
        demoremovespecialcharacter();
        System.out.println();

        System.out.println("5, remove extra spaces");
        demoremoveextraspaces();
        System.out.println();

        System.out.println("6, count words in a string");
        democountwords();
        System.out.println(); 

    }
}
