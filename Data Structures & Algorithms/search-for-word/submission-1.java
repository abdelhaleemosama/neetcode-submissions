class Solution {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (backtrack(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean backtrack(char[][] board, String word, int r, int c, int wordIndex) {
        if (r < 0 || c < 0 || r > board.length - 1 || c > board[0].length - 1
            || word.charAt(wordIndex) != board[r][c]) {
            return false;
        }

        if (wordIndex == word.length() - 1) {
            return true;
        }
        
        wordIndex++;

        char tmp = board[r][c];
        board[r][c] = '#';

        boolean found = backtrack(board, word, r + 1, c, wordIndex)
            || backtrack(board, word, r - 1, c, wordIndex)
            || backtrack(board, word, r, c + 1, wordIndex)
            || backtrack(board, word, r, c - 1, wordIndex);

        board[r][c] = tmp;

        return found;
    }
}
