import java.util.HashMap;
import java.util.Map;
import static java.util.Map.entry;

class Stack<T> {
    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
        }

        Node(T data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node top = null;

    void push(T data) {
        top = new Node(data, top);
    }

    void pop() {
        if (top == null) {
            System.out.println("nothing to pop");
            return;
        }
        top = top.next;
    }

    T getTop() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    void display() {
        Node trav = top;
        while (trav != null) {
            System.out.printf("%s -> ", trav.data);
            trav = trav.next;
        }
        System.out.println();
    }

    boolean isEmpty() {
        return top == null;
    }

    int size() {
        int size = 0;
        Node trav = top;
        while (trav != null) {
            size++;
            trav = trav.next;
        }
        return size;
    }
}

public class Infix_prefix_postfix {

    public static boolean isLeftAssociative(char op) {
        return switch (op) {
            case '+', '-', '*', '/', '%' -> true;
            case '^' -> false;
            default -> throw new IllegalArgumentException("Invalid operator: " + op);
        };
    }

    public static boolean isRightAssociative(char op) {
        return op == '^';
    }

    static boolean isOperator(char ch) {
        return "+-*/^".indexOf(ch) != -1;
    }

    static boolean isParenthesis(char ch) {
        return "()".indexOf(ch) != -1;
    }

    public static int precedence(char op) {
        return switch (op) {
            case '+', '-' -> 1;
            case '*', '/', '%' -> 2;
            case '^' -> 3;
            default -> -1; // Invalid operator
        };
    }

    static String convertInfixToPostfix(String str, boolean forPrefix) {
        Stack<Character> stack = new Stack<>();
        StringBuilder expression = new StringBuilder();
        for (char ch : str.toCharArray()) {
            if (isOperator(ch)) {
                while (true) {
                    Character top = stack.getTop();

                    if (top == null || !isOperator(ch)) {
                        break;
                    }

                    char topOperator = top;
                    int topOperatorPrecedence = precedence(topOperator);
                    int currentOperatorPrecedence = precedence(ch);
                    if (currentOperatorPrecedence < topOperatorPrecedence
                            || (currentOperatorPrecedence == topOperatorPrecedence
                                    && (forPrefix ? isRightAssociative(ch) : isLeftAssociative(ch)))) {
                        expression.append(topOperator);
                        stack.pop();
                    } else {
                        break;
                    }
                }
                stack.push(ch);
            } else if (isParenthesis(ch)) {
                // considering that all input are valid
                if (ch == ')') {
                    while (stack.getTop() != '(') {
                        expression.append(stack.getTop());
                        stack.pop();
                    }
                    stack.pop();
                } else {
                    stack.push(ch);
                }
            } else {
                expression.append(ch);
            }
        }

        while (!stack.isEmpty()) {
            expression.append(stack.getTop());
            stack.pop();
        }
        return expression.toString();
    }

    static void testInfixToPostFix() {
        Map.ofEntries(
                entry("A+B", "AB+"),
                entry("A-B", "AB-"),
                entry("A*B", "AB*"),
                entry("A/B", "AB/"),
                entry("A+B*C", "ABC*+"),
                entry("(A+B)*C", "AB+C*"),
                entry("A*(B+C)", "ABC+*"),
                entry("(A+B)*(C-D)", "AB+CD-*"),
                entry("A+B-C", "AB+C-"),
                entry("A+B/C", "ABC/+"),
                entry("(A-B)/C", "AB-C/"),
                entry("A*(B-C)/D", "ABC-*D/"),
                entry("A+B*C-D", "ABC*+D-"),
                entry("A*(B+C*D)", "ABCD*+*"),
                entry("((A+B)*C)-D", "AB+C*D-")).forEach((infix, postfix) -> {
                    if (!convertInfixToPostfix(infix, false).equals(postfix)) {
                        System.out.printf("❌Failed\t Infix: %s\t postfix:%s\n", infix, postfix);
                        System.out.println("Generetd postfix-> " + convertInfixToPostfix(infix, false));
                        System.exit(1);
                    }
                });
        System.out.println("✅ All infix equation converted to postfix successfully.");
    }

    static String convertInfixToPrefix(String src) {
        char arr[] = src.toCharArray();

        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            char temp = arr[i];
            arr[i++] = arr[j];
            arr[j--] = temp;
        }
        for (int j2 = 0; j2 < arr.length; j2++) {
            if (arr[j2] == '(') {
                arr[j2] = ')';
            } else if (arr[j2] == ')') {
                arr[j2] = '(';
            }
        }

        String postFix = convertInfixToPostfix(String.valueOf(arr), true);
        return new StringBuilder(postFix).reverse().toString();
    }

    static void testInfixToPrefix() {
        Map.ofEntries(
                entry("A+B", "+AB"),
                entry("A-B", "-AB"),
                entry("A*B", "*AB"),
                entry("A/B", "/AB"),
                entry("A+B*C", "+A*BC"),
                entry("(A+B)*C", "*+ABC"),
                entry("A*(B+C)", "*A+BC"),
                entry("(A+B)*(C-D)", "*+AB-CD"),
                entry("A+B-C", "-+ABC"),
                entry("A+B/C", "+A/BC"),
                entry("(A-B)/C", "/-ABC"),
                entry("A*(B-C)/D", "/*A-BCD"),
                entry("A+B*C-D", "-+A*BCD"),
                entry("A*(B+C*D)", "*A+B*CD"),
                entry("((A+B)*C)-D", "-*+ABCD")).forEach((infix, prefix) -> {
                    String convertedPrefix = convertInfixToPrefix(infix);
                    if (!convertedPrefix.equals(prefix)) {
                        System.out.println("❌Infix-Prefix Failed");
                        System.out.printf("Infix: %s\nExpected: %s\nActual: %s\n", infix, prefix, convertedPrefix);
                        System.exit(1);
                    }
                });
        System.out.println("All infix quation has been converted to prefix successfully. ✅");
    }

    static String convertPostFixToInfix(String str) {
        Stack<String> stack = new Stack<>();
        for (char ch : str.toCharArray()) {
            if (isOperator(ch)) {
                String second = stack.getTop();
                stack.pop();
                String first = stack.getTop();
                stack.pop();

                String equation = String.format("(%s%c%s)", first, ch, second);
                stack.push(equation);
            } else {
                stack.push(String.valueOf(ch));
            }
        }
        return stack.getTop();
    }

    static void testPostfixToInfix() {
        Map.ofEntries(
                entry("AB+", "(A+B)"),

                entry("AB-", "(A-B)"),

                entry("AB*", "(A*B)"),

                entry("AB/", "(A/B)"),

                entry("ABC*+", "(A+(B*C))"),

                entry("AB+C*", "((A+B)*C)"),

                entry("ABC+*", "(A*(B+C))"),

                entry("AB+CD-*", "((A+B)*(C-D))"),

                entry("AB+C-", "((A+B)-C)"),

                entry("ABC/+", "(A+(B/C))"),

                entry("AB-C/", "((A-B)/C)"),

                entry("ABC-*D/", "((A*(B-C))/D)"),

                entry("ABC*+D-", "((A+(B*C))-D)"),

                entry("ABCD*+*", "(A*(B+(C*D)))"),

                entry("AB+C*D-", "(((A+B)*C)-D)")).forEach((postfix, infix) -> {
                    String convertedInfix = convertPostFixToInfix(postfix);
                    if (!convertedInfix.equals(infix)) {
                        System.out.println("❌ Failed");
                        System.out.printf("Postfix: %s\nExpected Infix: %s%nAcutal Infix:%s%n", postfix, infix,
                                convertedInfix);
                        System.exit(1);
                    }
                });
        System.out.println("✅ Successfully converted all postfix to infix equation.");
    }

    static String convertPrefixToInfix(String str) {
        Stack<String> stack = new Stack<>();
        char arr[] = str.toCharArray();
        for (int i = arr.length - 1; i >= 0; i--) {
            if (isOperator(arr[i])) {
                String first = stack.getTop();
                stack.pop();
                String second = stack.getTop();
                stack.pop();
                String equation = String.format("(%s%c%s)", first, arr[i], second);
                stack.push(equation);
            } else {
                stack.push(String.valueOf(arr[i]));
            }
        }
        return stack.getTop();
    }

    static void testPrefixToInfix() {
        Map.ofEntries(
                entry("+AB", "(A+B)"),
                entry("-AB", "(A-B)"),
                entry("*AB", "(A*B)"),
                entry("/AB", "(A/B)"),
                entry("+A*BC", "(A+(B*C))"),
                entry("*+ABC", "((A+B)*C)"),
                entry("*A+BC", "(A*(B+C))"),
                entry("*+AB-CD", "((A+B)*(C-D))"),
                entry("-+ABC", "((A+B)-C)"),
                entry("+A/BC", "(A+(B/C))"),
                entry("/-ABC", "((A-B)/C)"),
                entry("/*A-BCD", "((A*(B-C))/D)"),
                entry("-+A*BCD", "((A+(B*C))-D)"),
                entry("*A+B*CD", "(A*(B+(C*D)))"),
                entry("-*+ABCD", "(((A+B)*C)-D)")).forEach((prefix, infix) -> {
                    String convertedInfix = convertPrefixToInfix(prefix);
                    if (!convertedInfix.equals(infix)) {
                        System.out.println("❌ Failed");
                        System.out.printf("Prefix: %s\nActual: %s%n: Expected: %s%n", prefix, convertedInfix, infix);
                        System.exit(1);
                    }
                });
        System.out.println("✅ Successfully converted all eqn prefix to infix");

    }

    static String convertPostfixToPrefix(String str) {
        Stack<String> stack = new Stack<>();
        char arr[] = str.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (isOperator(arr[i])) {
                String second = stack.getTop();
                stack.pop();
                String first = stack.getTop();
                stack.pop();
                String equation = String.format("%c%s%s", arr[i], first, second);
                stack.push(equation);
            } else {
                stack.push(String.valueOf(arr[i]));
            }
        }
        return stack.getTop();
    }

    static void testPostfixToPrefix() {
        Map.ofEntries(
                entry("AB+", "+AB"),
                entry("AB-", "-AB"),
                entry("AB*", "*AB"),
                entry("AB/", "/AB"),
                entry("ABC*+", "+A*BC"),
                entry("AB+C*", "*+ABC"),
                entry("ABC+*", "*A+BC"),
                entry("AB+CD-*", "*+AB-CD"),
                entry("AB+C-", "-+ABC"),
                entry("ABC/+", "+A/BC"),
                entry("AB-C/", "/-ABC"),
                entry("ABC-*D/", "/*A-BCD"),
                entry("ABC*+D-", "-+A*BCD"),
                entry("ABCD*+*", "*A+B*CD"),
                entry("AB+C*D-", "-*+ABCD")).forEach((postfix, prefix) -> {
                    String convertedPrefix = convertPostfixToPrefix(postfix);
                    if (!convertedPrefix.equals(prefix)) {
                        System.out.println("❌ Failed");
                        System.out.printf("Postfix: %s\n Expected: %s%n Actual: %s%n", postfix, prefix,
                                convertedPrefix);
                        System.exit(1);
                    }
                });
        System.out.println("✅post to pre");
    }

    static String convertPrefixToPostfix(String str) {
        Stack<String> stack = new Stack<>();
        char arr[] = str.toCharArray();
        for (int i = arr.length - 1; i >= 0; i--) {
            if (isOperator(arr[i])) {
                String first = stack.getTop();
                stack.pop();
                String second = stack.getTop();
                stack.pop();
                String equation = String.format("%s%s%c", first, second, arr[i]);
                stack.push(equation);
            } else {
                stack.push(String.valueOf(arr[i]));
            }
        }
        return stack.getTop();
    }

    static void testPrefixToPostfix() {
        Map.ofEntries(
                entry("+AB", "AB+"),
                entry("-AB", "AB-"),
                entry("*AB", "AB*"),
                entry("/AB", "AB/"),
                entry("+A*BC", "ABC*+"),
                entry("*+ABC", "AB+C*"),
                entry("*A+BC", "ABC+*"),
                entry("*+AB-CD", "AB+CD-*"),
                entry("-+ABC", "AB+C-"),
                entry("+A/BC", "ABC/+"),
                entry("/-ABC", "AB-C/"),
                entry("/*A-BCD", "ABC-*D/"),
                entry("-+A*BCD", "ABC*+D-"),
                entry("*A+B*CD", "ABCD*+*"),
                entry("-*+ABCD", "AB+C*D-")).forEach((prefix, postfix) -> {
                    String convertedPostfix = convertPrefixToPostfix(prefix);
                    if (!convertedPostfix.equals(postfix)) {
                        System.out.println("❌ Failed");
                        System.out.printf("Prefix: %s\n Expected: %s%n Actual: %s%n", prefix, postfix,
                                convertedPostfix);
                        System.exit(1);
                    }
                });
        System.out.println("✅ pre -> post");
    }

    public static void main(String[] args) {
        // testInfixToPostFix();
        // testInfixToPrefix();
        // testPostfixToInfix();
        // testPrefixToInfix();
        // testPostfixToPrefix();
        // testPrefixToPostfix();

        String infix = "(((((((A+B)*(C-D))/(E+(F*G)))-((H/I)+(J*(K-L))))+(M^(N-(O*P))))+(Q*(R+(S/T))))-U)";
        String convertedInfix = convertPostFixToInfix(
                convertPrefixToPostfix(
                        convertInfixToPrefix(
                                convertPrefixToInfix(
                                        convertPostfixToPrefix(
                                                convertInfixToPostfix(infix, false))))));
        if (!convertedInfix.equals(infix)) {
            System.out.printf("initial: %s\n final: %s%n", infix, convertedInfix);
        } else {
            System.out.println("✅");
        }

    }
}
