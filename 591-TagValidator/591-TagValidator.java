// Last updated: 12/28/2026, 12:02:23 PM
class Solution {
    public boolean isValid(String code) {
        Deque<String> stack = new ArrayDeque<>();
        int n = code.length();
        int i = 0;

        while (i < n) {
            // Must be wrapped in a valid closed tag: if stack is empty after the first root tag, invalid
            if (i > 0 && stack.isEmpty()) {
                return false;
            }

            if (code.startsWith("<![CDATA[", i)) {
                // CDATA can only appear inside a closed tag
                if (stack.isEmpty()) {
                    return false;
                }
                int endCdata = code.indexOf("]]>", i + 9);
                if (endCdata == -1) {
                    return false;
                }
                i = endCdata + 3;
            } else if (code.startsWith("</", i)) {
                int endTag = code.indexOf('>', i + 2);
                if (endTag == -1) {
                    return false;
                }
                String tagName = code.substring(i + 2, endTag);
                if (stack.isEmpty() || !stack.pop().equals(tagName)) {
                    return false;
                }
                i = endTag + 1;
            } else if (code.startsWith("<", i)) {
                int endTag = code.indexOf('>', i + 1);
                if (endTag == -1) {
                    return false;
                }
                String tagName = code.substring(i + 1, endTag);
                if (!isValidTagName(tagName)) {
                    return false;
                }
                stack.push(tagName);
                i = endTag + 1;
            } else {
                // Regular character outside of any tag is invalid
                if (stack.isEmpty()) {
                    return false;
                }
                i++;
            }
        }

        return stack.isEmpty();
    }

    private boolean isValidTagName(String s) {
        int len = s.length();
        if (len < 1 || len > 9) {
            return false;
        }
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            if (c < 'A' || c > 'Z') {
                return false;
            }
        }
        return true;
    }
}