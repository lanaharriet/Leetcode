// Last updated: 12/28/2026, 12:03:10 PM
class Solution {
    static class TrieNode {
        boolean isEnd;
        TrieNode[] children = new TrieNode[26];
    }

    private TrieNode root;

    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Arrays.sort(words, (a, b) -> Integer.compare(a.length(), b.length()));
        root = new TrieNode();
        List<String> result = new ArrayList<>();

        for (String word : words) {
            if (word.isEmpty()) continue;
            if (canForm(word.toCharArray(), 0, 0)) {
                result.add(word);
            } else {
                insert(word.toCharArray());
            }
        }

        return result;
    }

    private boolean canForm(char[] chars, int index, int count) {
        TrieNode curr = root;
        int n = chars.length;

        for (int i = index; i < n; i++) {
            int c = chars[i] - 'a';
            if (curr.children[c] == null) {
                return false;
            }
            curr = curr.children[c];
            if (curr.isEnd) {
                if (i == n - 1) {
                    return count >= 1;
                }
                if (canForm(chars, i + 1, count + 1)) {
                    return true;
                }
            }
        }

        return false;
    }

    private void insert(char[] chars) {
        TrieNode curr = root;
        for (char ch : chars) {
            int c = ch - 'a';
            if (curr.children[c] == null) {
                curr.children[c] = new TrieNode();
            }
            curr = curr.children[c];
        }
        curr.isEnd = true;
    }
}