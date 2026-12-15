class Solution {
    class Node {
        Node[] children = new Node[26];
        String word;
    }

    private Node root = new Node();
    private List<String> result = new ArrayList<>();

    public List<String> findWords(char[][] board, String[] words) {
        for (String word : words) {
            insert(word);
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                search(board, i, j, root);
            }
        }

        return result;
    }

    private void insert(String word) {
        Node current = root;

        for (char c : word.toCharArray()) {
            int index = c - 'a';

            if (current.children[index] == null) {
                current.children[index] = new Node();
            }

            current = current.children[index];
        }

        current.word = word;
    }

    private void search(char[][] board, int row, int col, Node node) {
        if (row < 0 || col < 0 || row >= board.length ||
            col >= board[0].length || board[row][col] == '#') {
            return;
        }

        char c = board[row][col];
        Node next = node.children[c - 'a'];

        if (next == null) {
            return;
        }

        if (next.word != null) {
            result.add(next.word);
            next.word = null;
        }

        board[row][col] = '#';

        search(board, row + 1, col, next);
        search(board, row - 1, col, next);
        search(board, row, col + 1, next);
        search(board, row, col - 1, next);

        board[row][col] = c;
    }
}
