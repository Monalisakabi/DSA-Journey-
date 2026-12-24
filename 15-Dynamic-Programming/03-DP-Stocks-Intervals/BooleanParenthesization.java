public class BooleanParenthesization {
    public static long countTrue(String expr) {
        int n = (expr.length() + 1) / 2;
        if (n == 0) {
            return 0;
        }

        long[][] trueWays = new long[n][n];
        long[][] falseWays = new long[n][n];

        for (int i = 0; i < n; i++) {
            if (expr.charAt(2 * i) == 'T') {
                trueWays[i][i] = 1;
            } else {
                falseWays[i][i] = 1;
            }
        }

        for (int length = 2; length <= n; length++) {
            for (int i = 0; i + length <= n; i++) {
                int j = i + length - 1;

                for (int k = i; k < j; k++) {
                    long lt = trueWays[i][k];
                    long lf = falseWays[i][k];
                    long rt = trueWays[k + 1][j];
                    long rf = falseWays[k + 1][j];
                    char op = expr.charAt(2 * k + 1);

                    if (op == '&') {
                        trueWays[i][j] += lt * rt;
                        falseWays[i][j] += lt * rf + lf * rt + lf * rf;
                    } else if (op == '|') {
                        trueWays[i][j] += lt * rt + lt * rf + lf * rt;
                        falseWays[i][j] += lf * rf;
                    } else if (op == '^') {
                        trueWays[i][j] += lt * rf + lf * rt;
                        falseWays[i][j] += lt * rt + lf * rf;
                    }
                }
            }
        }

        return trueWays[0][n - 1];
    }

    public static void main(String[] args) {
        System.out.println("True Ways: " + countTrue("T|F&T"));
    }
}