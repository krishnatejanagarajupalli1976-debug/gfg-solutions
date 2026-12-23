
class Solution {
    int minRow(int mat[][]) {
        int n = mat.length - 1;
        int m = mat[0].length - 1;

        int min_ones = Integer.MAX_VALUE;
        int ans = 1;

        for(int i = 0; i <= n; i++) {
            int count = 0;

            for(int j = 0; j <= m; j++) {
                if(mat[i][j] == 1) {
                    count++;
                }
            }

            if(count < min_ones) {
                min_ones = count;
                ans = i + 1;
            }
        }

        return ans;
    }
}
