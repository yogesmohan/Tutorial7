import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class PalindromePhrase {

    public static boolean isPalindrome(String text) {

        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        // Process only letters and numbers
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (Character.isLetterOrDigit(ch)) {

                ch = Character.toLowerCase(ch);

                stack.push(ch);
                queue.add(ch);
            }
        }

        // Compare Stack and Queue
        while (!stack.isEmpty()) {

            if (!stack.pop().equals(queue.remove())) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int T = Integer.parseInt(input.nextLine());

        for (int i = 0; i < T; i++) {

            String text = input.nextLine();

            if (isPalindrome(text)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }

        input.close();
    }
}
