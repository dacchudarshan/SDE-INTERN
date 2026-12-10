import java.util.Scanner;

public class TestQuestion
{
    // ============================================
    // QUESTION 1: SECRET WORD GAME - ANAGRAM CHECK
    // Implementation: Character Frequency Counting
    // ============================================

    static boolean isAnagram(String s1, String s2)
    {
        if (s1 == null || s2 == null)
            return false;

        // Convert uppercase English letters to lowercase
        if (s1.length() != s2.length())
            return false;

        int[] count = new int[26];

        for (int i = 0; i < s1.length(); i++)
        {
            char a = s1.charAt(i);
            char b = s2.charAt(i);

            if (a >= 'A' && a <= 'Z')
                a = (char)(a + 32);

            if (b >= 'A' && b <= 'Z')
                b = (char)(b + 32);

            // Check whether characters are English letters
            if (a < 'a' || a > 'z' ||
                b < 'a' || b > 'z')
                return false;

            // Increase first word frequency
            count[a - 'a']++;

            // Decrease second word frequency
            count[b - 'a']--;
        }

        // All character frequencies must be zero
        for (int i = 0; i < 26; i++)
        {
            if (count[i] != 0)
                return false;
        }

        return true;
    }


    // ============================================
    // QUESTION 2: BRACKET CHECKER
    // Implementation: Stack Using Character Array
    // ============================================

    // Extract only brackets from the given code
    static char[] getBraces(String code)
    {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < code.length(); i++)
        {
            char ch = code.charAt(i);

            if (ch == '(' || ch == ')' ||
                ch == '{' || ch == '}' ||
                ch == '[' || ch == ']')
            {
                result.append(ch);
            }
        }

        return result.toString().toCharArray();
    }

    static boolean isBalanced(String code)
    {
        if (code == null)
            return false;

        char[] braces = getBraces(code);

        // Implement stack using an array
        char[] stack = new char[braces.length];

        int top = -1;

        for (int i = 0; i < braces.length; i++)
        {
            char ch = braces[i];

            // Push opening brackets
            if (ch == '(' || ch == '{' || ch == '[')
            {
                stack[++top] = ch;
            }

            // Process closing brackets
            else
            {
                // No opening bracket available
                if (top == -1)
                    return false;

                // Pop the latest opening bracket
                char open = stack[top--];

                // Check matching bracket types
                if ((ch == ')' && open != '(') ||
                    (ch == '}' && open != '{') ||
                    (ch == ']' && open != '['))
                {
                    return false;
                }
            }
        }

        // Stack must be empty at the end
        return top == -1;
    }


    // ============================================
    // QUESTION 3: K-TH COACH FROM THE END
    // Implementation: Singly Linked List
    //              + Two Pointer Technique
    // ============================================

    static class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }

    // Create linked list using input values
    static Node createList(int n, Scanner sc)
    {
        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++)
        {
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if (head == null)
            {
                head = newNode;
                tail = newNode;
            }
            else
            {
                tail.next = newNode;
                tail = newNode;
            }
        }

        return head;
    }

    // Find the K-th node from the end
    static int kthFromEnd(Node head, int k)
    {
        if (head == null || k <= 0)
            return -1;

        Node fast = head;
        Node slow = head;

        // Move fast pointer K steps forward
        for (int i = 0; i < k; i++)
        {
            if (fast == null)
                return -1;

            fast = fast.next;
        }

        // Move both pointers together
        while (fast != null)
        {
            slow = slow.next;
            fast = fast.next;
        }

        // Slow points to the K-th node from end
        return slow.data;
    }


    // ============================================
    // QUESTION 4: RAINWATER STORAGE BETWEEN WALLS
    // Implementation: Two Pointer Algorithm
    // ============================================

    static long maxWater(int[] height)
    {
        if (height == null || height.length < 2)
            return 0;

        int left = 0;
        int right = height.length - 1;

        long maxWater = 0;

        while (left < right)
        {
            // Find the shorter wall
            int minHeight = Math.min(
                height[left],
                height[right]
            );

            // Calculate stored water
            long water = (long) minHeight * (right - left);

            // Update maximum water
            if (water > maxWater)
                maxWater = water;

            // Move the shorter wall
            if (height[left] < height[right])
            {
                left++;
            }
            else
            {
                right--;
            }
        }

        return maxWater;
    }


    // ============================================
    // MAIN METHOD - SELECT ANY ONE QUESTION
    // ============================================

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int choice = sc.nextInt();

        switch (choice)
        {
            // QUESTION 1
            case 1:
            {
                String s1 = sc.next();
                String s2 = sc.next();

                if (isAnagram(s1, s2))
                    System.out.println("YES");
                else
                    System.out.println("NO");

                break;
            }

            // QUESTION 2
            case 2:
            {
                sc.nextLine();

                String code = sc.nextLine();

                if (isBalanced(code))
                    System.out.println("YES");
                else
                    System.out.println("NO");

                break;
            }

            // QUESTION 3
            case 3:
            {
                int n = sc.nextInt();

                if (n < 1 || n > 100000)
                {
                    System.out.println(-1);
                    break;
                }

                Node head = createList(n, sc);

                int k = sc.nextInt();

                System.out.println(kthFromEnd(head, k));

                break;
            }

            // QUESTION 4
            case 4:
            {
                int n = sc.nextInt();

                if (n < 2 || n > 100000)
                {
                    System.out.println(0);
                    break;
                }

                int[] height = new int[n];

                for (int i = 0; i < n; i++)
                {
                    height[i] = sc.nextInt();
                }

                System.out.println(maxWater(height));

                break;
            }

            default:
            {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}
