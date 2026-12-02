import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class StackQueue {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int T = input.nextInt();
        input.nextLine();

        for (int i = 0; i < T; i++) {

            String str = input.nextLine();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int j = 0; j < str.length(); j++) {

                char ch = str.charAt(j);

                if (Character.isLetter(ch)) {
                    stack.push(ch);
                }

                else if (ch == '*') {

                    if (!stack.isEmpty()) {
                        char removed = stack.pop();
                        queue.add(removed);
                    }
                }
            }

            // Display Stack
            System.out.print("[ ");

            for (char ch : stack) {
                System.out.print(ch + " ");
            }

            System.out.print("] [ ");

            // Display Queue
            for (char ch : queue) {
                System.out.print(ch + " ");
            }

            System.out.println("]");
        }

        input.close();
    }
}
