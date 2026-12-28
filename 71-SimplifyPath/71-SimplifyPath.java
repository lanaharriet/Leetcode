// Last updated: 12/28/2026, 12:10:40 PM
class Solution {
    public String simplifyPath(String path) {
        String[] parts = path.split("/");
        String[] stack = new String[parts.length];
        int top = 0;

        for (String part : parts) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            }
            if (part.equals("..")) {
                if (top > 0) {
                    top--;
                }
            } else {
                stack[top++] = part;
            }
        }

        if (top == 0) {
            return "/";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < top; i++) {
            sb.append('/').append(stack[i]);
        }

        return sb.toString();
    }
}