// Last updated: 12/28/2026, 12:08:34 PM
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) {
            return 0;
        }

        // Two-end (bidirectional) BFS sets
        Set<String> startSet = new HashSet<>();
        Set<String> endSet = new HashSet<>();

        startSet.add(beginWord);
        endSet.add(endWord);

        int step = 1;

        while (!startSet.isEmpty() && !endSet.isEmpty()) {
            // Always expand from the smaller set to minimize branch factor
            if (startSet.size() > endSet.size()) {
                Set<String> temp = startSet;
                startSet = endSet;
                endSet = temp;
            }

            Set<String> nextLevel = new HashSet<>();

            for (String word : startSet) {
                char[] chars = word.toCharArray();

                for (int i = 0; i < chars.length; i++) {
                    char originalChar = chars[i];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == originalChar) continue;

                        chars[i] = c;
                        String nextWord = new String(chars);

                        if (endSet.contains(nextWord)) {
                            return step + 1;
                        }

                        if (dict.remove(nextWord)) {
                            nextLevel.add(nextWord);
                        }
                    }

                    chars[i] = originalChar;
                }
            }

            startSet = nextLevel;
            step++;
        }

        return 0;
    }
}