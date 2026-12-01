/*problem: decode compressed string
input : a3b4c2
output : aaabbbbcc
asumption : every char is followed by  single digits
the string builder 
tc : O(n)
sc : O(1)
*/

public class decodeComString 
{
    public static void testdecode(String input)
    
        System.out.println("Input: " + input); //print input
        System.out.println("Output: " + decode(input)); //print output
        System.out.println();
    }

    //decode method
    public static String decode(String input)
    {
        StringBuilder answer = new StringBuilder(); 
        
        for(int i = 0; i < input.length(); i=i+2) //i+=2 because we are processing two characters at a time
        {
            //read character
            char currentCharacter = input.charAt(i); //a b

            //read digits
            int number = input.charAt(i+1) - '0'; //convert char to int (parsing -- converting one fromat to other)
            // number = numbber *10 + (input.charAt(i+1) - '0'); //convert char to int (parsing -- converting one fromat to other)

            //append
            for(int count = 1; count <= number; count++) //append current character to answer string builder
            {
                answer.append(currentCharacter);
            }
            i++; //move to next character
        }   
        return answer.toString();
    }

    public static void main(String[] args)
    {
        testdecode("a3b4c2");
        testdecode("xlys");
        testdecode("m2m3");
    }
}
