<<<<<<< HEAD
public class dhurandhar  
{
    public static void print(char[] message)
    { 
=======
public class dhurandhar
{
    public static void print(char[] message)
    {
>>>>>>> backup-before-sync
        for(char ch : message)
        {
            System.out.print(ch);
        }
    }

    //vowels replace *
    public static void encriptionv1(char[] message)
    {
        for(int i = 0; i < message.length; i++)
        {
            if( message[i] == 'a' || message[i] == 'e' ||
<<<<<<< HEAD
                message[i] == 'i' ||message[i] == 'o' ||   
=======
                message[i] == 'i' ||message[i] == 'o' ||
>>>>>>> backup-before-sync
                message[i] == 'u' || message[i] == 'A'||
                message[i] == 'E' || message[i] == 'I' ||
                message[i] == 'O'|| message[i] == 'U')
            {
                message[i] = '*';
<<<<<<< HEAD
            }  
=======
            }
>>>>>>> backup-before-sync
        }
    }
    
    // encription method
    public static void encriptionv2(char[] message)
    {
        for(int i = 0; i < message.length; i++)
        {
        
            
        }
    }
<<<<<<< HEAD
    // description method  
=======
    // description method
>>>>>>> backup-before-sync
    public static void description(char[] message)
    {
        for(int i = 0; i < message.length; i++)
        {
            if(message[i] == '*')
            {
                message[i] = 'q';
            }
        }
    }

    //encripted
<<<<<<< HEAD
    static string1 encrypt(string1 message)
    {
        string1 result = "";
=======
    static String encrypt(String message)
    {
        String result = "";
>>>>>>> backup-before-sync

        for (int i = 0; i < message.length(); i++)
        {
            char ch = message.charAt(i);
            result = result + (char)(ch + 3);
        }

        return result;
    }
    //decripted
<<<<<<< HEAD
    static string1 decrypt(string1 message)
    {
        string1 result = "";
=======
    static String decrypt(String message)
    {
        String result = "";
>>>>>>> backup-before-sync

        for (int i = 0; i < message.length(); i++)
        {
            char ch = message.charAt(i);
            result = result + (char)(ch - 3);
        }

        return result;
    }

    //print array
    public static void printArray(char[] array)
    {
        for(int i = 0; i < array.length; i++)
        {
            System.out.print(array[i]);
        }
    }

<<<<<<< HEAD
    public static void main(string1[] args) 
    {
        string1 msg = "Hi Hamza, How are you?";
=======
    public static void main(String[] args)
    {
        String msg = "Hi Hamza, How are you?";
>>>>>>> backup-before-sync
        char[] message = msg.toCharArray();

        print(message);

<<<<<<< HEAD
        string1 encrypted = encrypt(msg);

        string1 Decripted = decrypt(msg);
=======
        String encrypted = encrypt(msg);

        String Decripted = decrypt(msg);
>>>>>>> backup-before-sync

        System.err.println("\nEncrypted : " + encrypted);
        System.err.println("Decripted : "+ Decripted);
    }
}
