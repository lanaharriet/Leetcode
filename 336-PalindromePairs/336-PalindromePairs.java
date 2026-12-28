// Last updated: 12/28/2026, 12:04:18 PM
class Solution {
    static class TrieNode {
        int index = -1;
        int[] restList = new int[0];
        int restCount = 0;
        TrieNode[] children = new TrieNode[26];

        void addRest(int idx) {
            if (restCount == restList.length) {
                int newCap = restCount == 0 ? 2 : restCount * 2;
                int[] next = new int[newCap];
                System.arraycopy(restList, 0, next, 0, restCount);
                restList = next;
            }
            restList[restCount++] = idx;
        }
    }

    public List<List<Integer>> palindromePairs(String[] words) {
        List<List<Integer>> result = new ArrayList<>();
        TrieNode root = new TrieNode();

        for (int i = 0; i < words.length; i++) {
            addWord(root, words[i], i);
        }

        for (int i = 0; i < words.length; i++) {
            search(root, words[i], i, result);
        }

        return result;
    }

    private void addWord(TrieNode root, String word, int index) {
        TrieNode curr = root;
        char[] chars = word.toCharArray();
        int len = chars.length;

        for (int i = len - 1; i >= 0; i--) {
            if (isPalindrome(chars, 0, i)) {
                curr.addRest(index);
            }
            int c = chars[i] - 'a';
            if (curr.children[c] == null) {
                curr.children[c] = new TrieNode();
            }
            curr = curr.children[c];
        }
        curr.index = index;
        curr.addRest(index);
    }

    private void search(TrieNode root, String word, int index, List<List<Integer>> result) {
        TrieNode curr = root;
        char[] chars = word.toCharArray();
        int len = chars.length;

        for (int i = 0; i < len; i++) {
            if (curr.index >= 0 && curr.index != index && isPalindrome(chars, i, len - 1)) {
                result.add(Arrays.asList(index, curr.index));
            }
            int c = chars[i] - 'a';
            curr = curr.children[c];
            if (curr == null) return;
        }

        for (int k = 0; k < curr.restCount; k++) {
            int otherIndex = curr.restList[k];
            if (otherIndex != index) {
                result.add(Arrays.asList(index, otherIndex));
            }
        }
    }

    private boolean isPalindrome(char[] s, int left, int right) {
        while (left < right) {
            if (s[left++] != s[right--]) {
                return false;
            }
        }
        return true;
    }
}