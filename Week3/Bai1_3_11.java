import java.util.Scanner;
import java.util.Stack;

public class Bai1_3_11 {

    public static double evaluate(String postfix) {
        Stack<Double> stack = new Stack<Double>();
        Scanner tokens = new Scanner(postfix);

        while (tokens.hasNext()) {
            String t = tokens.next();

            if (t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/")) {
                if (stack.size() < 2) throw new IllegalArgumentException("Biểu thức không hợp lệ");
                double b = stack.pop();
                double a = stack.pop();
                switch (t) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/": stack.push(a / b); break;
                }
            } else {
                stack.push(Double.parseDouble(t));
            }
        }

        if (stack.size() != 1) throw new IllegalArgumentException("Biểu thức không hợp lệ");
        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) continue;
            System.out.println(evaluate(line));
        }
    }
}
