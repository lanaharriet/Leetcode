// Last updated: 12/28/2026, 12:01:36 PM
class WordFilter {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[27]; // 26 letters + '{'
        int weight = -1;
    }

    private final TrieNode root;

    public WordFilter(String[] words) {
        root = new TrieNode();

        for (int index = 0; index < words.length; index++) {
            String word = words[index];
            int len = word.length();

            // Insert combinations: suffix + "{" + word
            // For example, "apple" -> "{apple", "e{apple", "le{apple", ...
            for (int i = 0; i <= len; i++) {
                String key = word.substring(i) + "{" + word;
                insert(key, index);
            }
        }
    }

    private void insert(String s, int weight) {
        TrieNode curr = root;
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a'; // '{' - 'a' = 26
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
            curr.weight = weight;
        }
    }

    public int f(String pref, String suff) {
        String query = suff + "{" + pref;
        TrieNode curr = root;

        for (int i = 0; i < query.length(); i++) {
            int idx = query.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return -1;
            }
            curr = curr.children[idx];
        }

        return curr.weight;
    }
}

/**
 * Your WordFilter object will be instantiated and called as such:
 * WordFilter obj = new WordFilter(words);
 * int param_1 = obj.f(pref,suff);
 */