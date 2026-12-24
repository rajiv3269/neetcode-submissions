class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // very intuitive solution
        // check wether target belongs in between first and last elemnt
        // we can say that is the exact column wehere our target lies
        // do one more binary search from there
        int top = 0;
        int bottom = matrix.length - 1;
        while (top <= bottom) {
            int mid = (top + bottom) / 2;
            if (target >= matrix[mid][0] && target <= matrix[mid][matrix[0].length - 1]) {
                return binarySearch(matrix[mid], target);
            } else if (target > matrix[mid][matrix[0].length - 1]) {
                top = mid + 1;
            } else {
                bottom = mid - 1;
            }
        }
        return false;
    }

    public boolean binarySearch(int[] row, int target) {
        int l = 0;
        int r = row.length - 1;
        while (l <= r) {
            int mid = (l + r) / 2;
            if (target > row[mid]) {
                l = mid + 1;
            } else if (target == row[mid])
                return true;
            else {
                r = mid - 1;
            }
        }
        return false;
    }
}
