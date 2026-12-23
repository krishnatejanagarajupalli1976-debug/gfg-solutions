
class Solution {
    static ArrayList<Integer> snakePattern(int matrix[][]) {
        ArrayList<Integer> res = new ArrayList<>();

        int row_start = 0, rowend = matrix.length - 1;
        int col_start = 0, colend = matrix[0].length - 1;

        for(int i = row_start; i <= rowend; i++) {
            if(i % 2 == 0) {
                for(int j = col_start; j <= colend; j++) {
                    res.add(matrix[i][j]);
                }
            }
            else {
                for(int j = colend; j >= col_start; j--) {
                    res.add(matrix[i][j]);
                }
            }
        }

        return res;
    }
}
