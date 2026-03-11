import java.util.*;

public class StackExpression {
    static int precedence(char c) {
        if (c == '+' || c == '-') return 1;
        if (c == '*' || c == '/') return 2;
        if (c == '^') return 3;
        return -1;
    }
  
    static String infixToPostfix(String exp) {
        Stack<Character> stack = new Stack<>();
        String result = "";

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if (Character.isDigit(c)) {
                result += c;
            }

            else if (c == '(') {
                stack.push(c);
                System.out.println("Push " + c);
            }

            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    System.out.println("Pop: " + stack.peek());
                    result += stack.pop();
                }
                stack.pop();
            }

            else {
                while (!stack.isEmpty() &&
                        precedence(c) <= precedence(stack.peek())) {

                    System.out.println("Pop: " + stack.peek());
                    result += stack.pop();
                }
                stack.push(c);
                System.out.println("Push: " + c);
            }
        }

        while (!stack.isEmpty()) {
            System.out.println("Pop " + stack.peek());
            result += stack.pop();
        }
        return result;
    }

    static int evaluatePostfix(String exp) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if (Character.isDigit(c)) {
                stack.push(c - '0');
            } else {
                int b = stack.pop();
                int a = stack.pop();

                switch (c) {
                    case '+': stack.push(a + b); break;
                    case '-': stack.push(a - b); break;
                    case '*': stack.push(a * b); break;
                    case '/': stack.push(a / b); break;
                }
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input Infix: ");
        String infix = sc.next();

        String postfix = infixToPostfix(infix);
        System.out.println("Postfix: " + postfix);

        int result = evaluatePostfix(postfix);
        System.out.println("Hasil: " + result);
    }
}
