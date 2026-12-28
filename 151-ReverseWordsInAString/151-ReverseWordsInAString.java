// Last updated: 12/28/2026, 12:07:23 PM
class Solution {
    public String reverseWords(String s) {
        char[] chars = s.toCharArray();
        int n = chars.length;

        // Step 1: Reverse the entire string array
        reverse(chars, 0, n - 1);

        // Step 2: Reverse each individual word
        reverseEachWord(chars, n);

        // Step 3: Clean up extra spaces
        return cleanSpaces(chars, n);
    }

    private void reverse(char[] a, int i, int j) {
        while (i < j) {
            char temp = a[i];
            a[i++] = a[j];
            a[j--] = temp;
        }
    }

    private void reverseEachWord(char[] a, int n) {
        int i = 0, j = 0;
        while (i < n) {
            while (i < j || (i < n && a[i] == ' ')) i++;
            while (j < i || (j < n && a[j] != ' ')) j++;
            reverse(a, i, j - 1);
        }
    }

    private String cleanSpaces(char[] a, int n) {
        int i = 0, j = 0;
        while (j < n) {
            while (j < n && a[j] == ' ') j++;             // Skip spaces
            while (j < n && a[j] != ' ') a[i++] = a[j++]; // Keep word characters
            while (j < n && a[j] == ' ') j++;             // Skip spaces
            if (j < n) a[i++] = ' ';                      // Add single space between words
        }
        return new String(a, 0, i);
    }
}