import java.util.*;  
  
public class Anagram    
{  
 
    public static boolean isAnagram(String s, String t) {

        if(s.length() != t.length())
        {
            return false;
        }

        boolean isValid = true; 

        HashMap<Character, Integer> map1 = new HashMap<>();
        //HashMap<Character, Integer> map2 = new HashMap<>();

        // Count characters in string s
        for(int i = 0; i < s.length(); i++)//time complexity for length() method is O(n)
        {
            char ch = s.charAt(i);

            if(map1.containsKey(ch))
            {
                Integer count = map1.get(ch);
                count++;
                map1.put(ch, count);
            }
            else{
                map1.put(ch, 1);
            }
        }

        //printing hashmap 
        for(Character ch: map1.keySet())
        {
            System.out.println(ch + " " + map1.get(ch));
        }

        for(int i = 0; i < t.length(); i++)//time complexity for length() method is O(n)
        {
            char ch = t.charAt(i);
            if(!map1.containsKey(ch))
            {
                isValid = false;
                return isValid;
            }
            else
            {
                Integer count = map1.get(ch);
                count--;
                map1.put(ch, count);
            }
        }
        //check if all the keys have zeros
        if(isValid == true)
        {
            for(Character ch: map1.keySet())
            {
                Integer count = map1.get(ch);
                if(count != 0)
                {
                    isValid = false;
                    break;
                }
            }
        }
        return isValid;
    }
    public static void main(String[] args)
    {
        String str1 = "asgsadkjiww";
        String str2 = "esafiknalkn";

        boolean result = isAnagram(str1, str2);
        System.out.println("The anagram is : " + result);
    }
}
