package Chatbot;

import java.util.Stack;

public class Calculator {

    /**
     * Evaluate mathematical expression
     */
    public String calculate(String expression) {

        try {

            expression = expression.replaceAll("\\s+", "");

            double result = evaluate(expression);

            if (result == (long) result) {
                return String.valueOf((long) result);
            }

            return String.format("%.2f", result);

        } catch (Exception e) {

            return "Invalid Mathematical Expression.";

        }

    }

    // ===============================
    // Expression Evaluator
    // ===============================

    private double evaluate(String expression) {

        Stack<Double> values = new Stack<>();
        Stack<Character> operators = new Stack<>();

        int i = 0;

        while (i < expression.length()) {

            char ch = expression.charAt(i);

            // Number
            if (Character.isDigit(ch) || ch == '.') {

                StringBuilder number = new StringBuilder();

                while (i < expression.length() &&
                        (Character.isDigit(expression.charAt(i))
                                || expression.charAt(i) == '.')) {

                    number.append(expression.charAt(i));
                    i++;

                }

                values.push(Double.parseDouble(number.toString()));

                continue;
            }

            // (
            if (ch == '(') {

                operators.push(ch);

            }

            // )
            else if (ch == ')') {

                while (!operators.isEmpty() &&
                        operators.peek() != '(') {

                    values.push(applyOperator(
                            operators.pop(),
                            values.pop(),
                            values.pop()
                    ));

                }

                operators.pop();

            }

            // Operator
            else if (isOperator(ch)) {

                while (!operators.isEmpty()
                        && precedence(operators.peek()) >= precedence(ch)) {

                    values.push(applyOperator(
                            operators.pop(),
                            values.pop(),
                            values.pop()
                    ));

                }

                operators.push(ch);

            }

            i++;

        }

        while (!operators.isEmpty()) {

            values.push(applyOperator(
                    operators.pop(),
                    values.pop(),
                    values.pop()
            ));

        }

        return values.pop();

    }

    // ===============================

    private boolean isOperator(char ch) {

        return ch == '+' ||
                ch == '-' ||
                ch == '*' ||
                ch == '/';

    }

    // ===============================

    private int precedence(char operator) {

        switch (operator) {

            case '+':
            case '-':
                return 1;

            case '*':
            case '/':
                return 2;

        }

        return 0;

    }

    // ===============================

    private double applyOperator(char operator,
                                 double b,
                                 double a) {

        switch (operator) {

            case '+':
                return a + b;

            case '-':
                return a - b;

            case '*':
                return a * b;

            case '/':

                if (b == 0)
                    throw new ArithmeticException();

                return a / b;

        }

        return 0;

    }

}