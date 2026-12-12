class Solution {
    public boolean isValidSudoku(char[][] board) {
        final int[][] rows = new int[9][10];
        final int[][] cols = new int[9][10];
        final int[][] grids = new int[9][10];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c == '.')
                    continue;

                if (rows[i][c - '0'] == 1 || cols[j][c - '0'] == 1
                    || grids[(i / 3 * 3 + j / 3)][c - '0'] == 1) {
                    return false;
                }
                rows[i][c - '0'] = 1;
                cols[j][c - '0'] = 1;
                grids[(i / 3 * 3 + j / 3)][c - '0'] = 1;
            }
        }
        return true;
    }
}
