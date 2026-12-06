import java.util.Scanner;
import java.util.Stack;

public class Bai1_3_10 {

    private static int precedence(char op) {
        switch (op) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            default:  return 0;
        }
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    public static String infixToPostfix(String infix) {
        StringBuilder output = new StringBuilder();
        Stack<Character> ops = new Stack<Character>();

        int i = 0;
        while (i < infix.length()) {
            char c = infix.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
            } else if (Character.isLetterOrDigit(c) || c == '.') {
                int j = i;
                while (j < infix.length()
                        && (Character.isLetterOrDigit(infix.charAt(j)) || infix.charAt(j) == '.')) {
                    j++;
                }
                output.append(infix, i, j).append(' ');
                i = j;
            } else if (c == '(') {
                ops.push(c);
                i++;
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    output.append(ops.pop()).append(' ');
                }
                if (ops.isEmpty()) {
                    throw new IllegalArgumentException("Thừa dấu ngoặc đóng");
                }
                ops.pop();
                i++;
            } else if (isOperator(c)) {
                while (!ops.isEmpty() && ops.peek() != '('
                        && precedence(ops.peek()) >= precedence(c)) {
                    output.append(ops.pop()).append(' ');
                }
                ops.push(c);
                i++;
            } else {
                throw new IllegalArgumentException("Ký tự không hợp lệ: " + c);
            }
        }

        while (!ops.isEmpty()) {
            char op = ops.pop();
            if (op == '(') {
                throw new IllegalArgumentException("Thừa dấu ngoặc mở");
            }
            output.append(op).append(' ');
        }

        return output.toString().trim();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) continue;
            System.out.println(infixToPostfix(line));
        }
    }
}