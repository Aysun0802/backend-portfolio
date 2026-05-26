package basics;
public class matrixmultip {
     public class MatrixMultiplication {
    public static void main(String[] args) {

        int[][] matrix1 = {
            {1, 2, 3},
            {2, 4, 5},
            {7, 8, 9}
        };

        int[][] matrix2 = {
            {5, 6, 7},
            {8, 9, 10},
            {4, 5, 6}
        };

       
        int[][] result = new int[3][3];

        for (int i = 0; i < 3; i++) {          // rows of matrix1
            for (int j = 0; j < 3; j++) {      // columns of matrix2
                for (int k = 0; k < 3; k++) {  // multiplication
                    result[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }

       
        System.out.println("Result matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}
    
}
