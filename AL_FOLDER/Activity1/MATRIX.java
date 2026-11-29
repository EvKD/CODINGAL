import java.util.Scanner;

class MATRIX {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int saddlePrice = -1;

        for (int i = 0; i < n; i++) {

            int minValue = matrix[i][0];
            int colIndex = 0;

            // Find minimum in row
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] < minValue) {
                    minValue = matrix[i][j];
                    colIndex = j;
                }
            }

            // Check if it is maximum in its column
            boolean isSaddle = true;

            for (int k = 0; k < n; k++) {
                if (matrix[k][colIndex] > minValue) {
                    isSaddle = false;
                    break;
                }
            }

            if (isSaddle) {
                saddlePrice = minValue;
                break;
            }
        }

        System.out.println(saddlePrice);
        sc.close();
    }
}