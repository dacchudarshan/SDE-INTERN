public class dhurandhar  
{
    public static void print(char[] message)
    { 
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
                message[i] == 'i' ||message[i] == 'o' ||   
                message[i] == 'u' || message[i] == 'A'||
                message[i] == 'E' || message[i] == 'I' ||
                message[i] == 'O'|| message[i] == 'U')
            {
                message[i] = '*';
            }  
        }
    }
    
    // encription method
    public static void encriptionv2(char[] message)
    {
        for(int i = 0; i < message.length; i++)
        {
        
            
        }
    }
    // description method  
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
    static string1 encrypt(string1 message)
    {
        string1 result = "";

        for (int i = 0; i < message.length(); i++)
        {
            char ch = message.charAt(i);
            result = result + (char)(ch + 3);
        }

        return result;
    }
    //decripted
    static string1 decrypt(string1 message)
    {
        string1 result = "";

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

    public static void main(string1[] args) 
    {
        string1 msg = "Hi Hamza, How are you?";
        char[] message = msg.toCharArray();

        print(message);

        string1 encrypted = encrypt(msg);

        string1 Decripted = decrypt(msg);

        System.err.println("\nEncrypted : " + encrypted);
        System.err.println("Decripted : "+ Decripted);
    }
}
