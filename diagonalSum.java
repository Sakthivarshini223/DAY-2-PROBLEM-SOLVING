public class diagonalSum {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int n = matrix.length;
        int leftSum = 0, rightSum = 0;

        for (int i = 0; i < n; i++) {
            leftSum += matrix[i][i];
            rightSum += matrix[i][n - 1 - i];
        }

        System.out.println("Left Diagonal Sum = " + leftSum);
        System.out.println("Right Diagonal Sum = " + rightSum);
    }
}
