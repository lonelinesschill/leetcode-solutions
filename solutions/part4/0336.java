import java.util.*;

class Solution {
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        List<Integer> palindromeIndexes = new ArrayList<>();
        int wordIndex = -1;
    }

    private TrieNode root;

    public List<List<Integer>> palindromePairs(String[] words) {
        root = new TrieNode();

        for (int i = 0; i < words.length; i++) {
            addWord(words[i], i);
        }

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            searchWord(words[i], i, result);
        }

        return result;
    }

    private void addWord(String word, int index) {
        TrieNode node = root;

        for (int i = word.length() - 1; i >= 0; i--) {
            if (isPalindrome(word, 0, i)) {
                node.palindromeIndexes.add(index);
            }

            int letter = word.charAt(i) - 'a';

            if (node.children[letter] == null) {
                node.children[letter] = new TrieNode();
            }

            node = node.children[letter];
        }

        node.wordIndex = index;
        node.palindromeIndexes.add(index);
    }

    private void searchWord(String word, int index,
                            List<List<Integer>> result) {
        TrieNode node = root;

        for (int i = 0; i < word.length(); i++) {
            if (node.wordIndex != -1
                    && node.wordIndex != index
                    && isPalindrome(word, i, word.length() - 1)) {
                result.add(Arrays.asList(index, node.wordIndex));
            }

            int letter = word.charAt(i) - 'a';
            node = node.children[letter];

            if (node == null) {
                return;
            }
        }

        for (int other : node.palindromeIndexes) {
            if (other != index) {
                result.add(Arrays.asList(index, other));
            }
        }
    }

    private boolean isPalindrome(String word, int left, int right) {
        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
