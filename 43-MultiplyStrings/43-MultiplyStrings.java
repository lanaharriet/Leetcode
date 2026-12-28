// Last updated: 12/28/2026, 12:12:09 PM
class Solution {
    public String multiply(String num1, String num2) {
        if ("0".equals(num1) || "0".equals(num2)) {
            return "0";
        }

        int m = num1.length();
        int n = num2.length();
        int[] pos = new int[m + n];

        char[] s1 = num1.toCharArray();
        char[] s2 = num2.toCharArray();

        for (int i = m - 1; i >= 0; i--) {
            int d1 = s1[i] - '0';
            for (int j = n - 1; j >= 0; j--) {
                int mul = d1 * (s2[j] - '0');
                int p1 = i + j;
                int p2 = i + j + 1;
                int sum = mul + pos[p2];

                pos[p1] += sum / 10;
                pos[p2] = sum % 10;
            }
        }

        int start = 0;
        while (start < pos.length && pos[start] == 0) {
            start++;
        }

        char[] result = new char[pos.length - start];
        for (int i = 0; i < result.length; i++) {
            result[i] = (char) (pos[start + i] + '0');
        }

        return new String(result);
    }
}