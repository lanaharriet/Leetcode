// Last updated: 12/28/2026, 12:06:05 PM
class Solution {
    public int calculate(String s) {
        int len = s.length();
        int[] stack = new int[len];
        int top = -1;

        int result = 0;
        int num = 0;
        int sign = 1;

        for (int i = 0; i < len; i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                num = num * 10 + (ch - '0');
            } else if (ch == '+') {
                result += sign * num;
                num = 0;
                sign = 1;
            } else if (ch == '-') {
                result += sign * num;
                num = 0;
                sign = -1;
            } else if (ch == '(') {
                stack[++top] = result;
                stack[++top] = sign;
                result = 0;
                sign = 1;
            } else if (ch == ')') {
                result += sign * num;
                num = 0;
                result *= stack[top--];
                result += stack[top--];
            }
        }

        result += sign * num;
        return result;
    }
}