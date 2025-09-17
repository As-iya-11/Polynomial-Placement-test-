import java.math.BigInteger;

public class Solve2PolynomialC {

    public static void main(String[] args) {
        // Step 1: Define x values and f(x) from base/value pairs
        int[] x = {1, 2, 3}; // x values (base)
        BigInteger[] fx = new BigInteger[3];

        // Step 2: Convert values from given base to decimal
        fx[0] = new BigInteger("4", 10);      // f(1) = 4
        fx[1] = new BigInteger("111", 2);     // f(2) = 7
        fx[2] = new BigInteger("12", 10);     // f(3) = 12

        // Step 3: Set up matrix for system of equations
        double[][] mat = new double[3][4];
        for (int i = 0; i < 3; i++) {
            mat[i][0] = Math.pow(x[i], 2);          // a coefficient
            mat[i][1] = x[i];                       // b coefficient
            mat[i][2] = 1;                          // c coefficient
            mat[i][3] = fx[i].doubleValue();        // f(x)
        }

        // Step 4: Solve the system
        double[] result = gaussianElimination(mat);

        // Step 5: Output the coefficients
        System.out.printf("a = %.2f\n", result[0]);
        System.out.printf("b = %.2f\n", result[1]);
        System.out.printf("c = %.2f\n", result[2]);
        System.out.println("✅ Final value of c: " + result[2]);
    }

    // Gaussian Elimination for 3x3 system
    private static double[] gaussianElimination(double[][] matrix) {
        int n = 3;
        for (int i = 0; i < n; i++) {
            double diag = matrix[i][i];
            for (int j = 0; j <= n; j++) {
                matrix[i][j] /= diag;
            }
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = matrix[k][i];
                    for (int j = 0; j <= n; j++) {
                        matrix[k][j] -= factor * matrix[i][j];
                    }
                }
            }
        }
        return new double[]{matrix[0][3], matrix[1][3], matrix[2][3]};
    }
}
