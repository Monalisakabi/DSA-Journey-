public class ParsingABooleanExpression {

    static int index = 0;

    public static boolean parseBoolExpr(String expression) {
        index = 0;
        return evaluate(expression);
    }

    private static boolean evaluate(String expression) {

        char ch = expression.charAt(index);

        // True or False
        if (ch == 't' || ch == 'f') {
            index++;
            return ch == 't';
        }

        // NOT operator
        if (ch == '!') {

            index += 2; // Skip ! and (

            boolean result = !evaluate(expression);

            index++; // Skip )

            return result;
        }

        // AND or OR operator
        char operator = ch;
        index += 2; // Skip operator and (

        boolean result = operator == '&';

        while (expression.charAt(index) != ')') {

            if (expression.charAt(index) == ',') {
                index++;
                continue;
            }

            boolean value = evaluate(expression);

            if (operator == '&') {
                result = result && value;
            } else {
                result = result || value;
            }
        }

        index++; // Skip )

        return result;
    }

    public static void main(String[] args) {

        String expression = "|(&(t,f,t),!(t))";

        System.out.println(
                "Boolean Result: " + parseBoolExpr(expression)
        );
    }
}