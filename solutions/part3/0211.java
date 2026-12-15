class WordDictionary {
    class Node {
        Node[] children = new Node[26];
        boolean isEnd;
    }

    private Node root;

    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node current = root;

        for (char c : word.toCharArray()) {
            int index = c - 'a';

            if (current.children[index] == null) {
                current.children[index] = new Node();
            }

            current = current.children[index];
        }

        current.isEnd = true;
    }

    public boolean search(String word) {
        return searchWord(word, 0, root);
    }

    private boolean searchWord(String word, int index, Node current) {
        if (index == word.length()) {
            return current.isEnd;
        }

        char c = word.charAt(index);

        if (c == '.') {
            for (Node next : current.children) {
                if (next != null && searchWord(word, index + 1, next)) {
                    return true;
                }
            }

            return false;
        }

        int position = c - 'a';

        if (current.children[position] == null) {
            return false;
        }

        return searchWord(word, index + 1, current.children[position]);
    }
}
