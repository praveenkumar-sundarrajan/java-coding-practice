Input: grid = [[4,3,2,-1],[3,2,1,-1],[1,1,-1,-2],[-1,-1,-2,-3]] 
Output: 8 Explanation: There are 8 negatives number in the matrix.
Example 2: Input: grid = [[3,2],[1,0]] Output: 0 optimal

class Solution {
    public int countNegatives(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int row = m - 1;  // bottom row
        int col = 0;      // left column
        int count = 0;

        while (row >= 0 && col < n) {
            if (grid[row][col] < 0) {
                count += (n - col); // all right elements are negative
                row--;              // move up
            } else {
                col++;              // move right
            }
        }

        return count;
    }
}
