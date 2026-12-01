//problem : valid palindrome
//approach 1 : Reverse String
//class used: StringBuilder
//reason : string builder provides reverse method
//easy to understand the logic
//good starting approach
//time complexisty: o(n)  n = length of input string
//space complexity: o(n)  n = length of input string

public class isPalindrome 
{
    //testing
    public static void testpalindrome(String input)
    {
        boolean result = isPalindrome(input);

        System.out.println("Input: " + input); //print input
        System.out.println("Output: " + result); //print output
        System.out.println();
    }

    //write logic here
    //return true if palindrome
    public static boolean isPalindrome(String input) 
    {
        //step 1: convert everthing to lower case
        //because -- A should be treated same 
        input = input.toLowerCase(); //madam java

        //step 2: keep only letters and digits.  //madamjava
        //ignore : spaces, commas, full stops, colons, etc

        String cleaned = "";

        for (int i = 0; i < input.length(); i++) 
        {
            char currentcharacter = input.charAt(i);  //currentcharacter = m
            if (Character.isLetterOrDigit(currentcharacter))  //character is inbuilt class it has 
                                                              // evrthing word and digit
            {
                cleaned += currentcharacter; //append to cleaned string 
            }
        }

        // step 3 : reverse the cleaned string
        StringBuilder builder = new StringBuilder(cleaned);
        String reversed = builder.reverse().toString(); //reverse the string

        //step 4 : compare cleaned and reversed string
        return cleaned.equals(reversed); //return true if palindrome
    }
    
    public static void main(String[] args) 
    {
        //text cases
        testpalindrome("madam");
        testpalindrome("race a car");
        testpalindrome("reciver");
        testpalindrome("hello");
        testpalindrome("A man, a plan, a canal: Panama");
        testpalindrome("race a car");
        testpalindrome("121");
        testpalindrome("1@2@3@4@3@2@1");
    }
}
