import java.math.BigInteger;

public class SolvePolynomialC {
    public static void main(String[] args) {
        // Step 1: Define x values and f(x) from base/value pairs
        int[] x = {3, 3, 6}; // Base values (x values)
        BigInteger[] fx = new BigInteger[3];

        // Step 2: Convert values from given base to decimal
        fx[0] = new BigInteger("2122212201122002221120200210011020220200", 3);
        fx[1] = new BigInteger("20120221122211000100210021102001201112121", 3);
        fx[2] = new BigInteger("20220554335330240002224253", 6);

        // Step 3: Set up equations f(x) = ax^2 + bx + c
        // Build matrix:
        double[][] mat = new double[3][4];
        for (int i = 0; i < 3; i++) {
            mat[i][0] = x[i] * x[i];        // x^2
            mat[i][1] = x[i];               // x
            mat[i][2] = 1;                  // constant term
            mat[i][3] = fx[i].doubleValue(); // f(x)
        }

        // Step 4: Solve using Gaussian Elimination
        double[] solution = gaussianElimination(mat);

        // Step 5: Print result
        System.out.printf("a = %.4f\n", solution[0]);
        System.out.printf("b = %.4f\n", solution[1]);
        System.out.printf("c = %.4f\n", solution[2]);
        System.out.println("✅ Final Answer (value of c): " + solution[2]);
    }

    // Gaussian Elimination Solver for 3x3 system
    private static double[] gaussianElimination(double[][] mat) {
        int n = 3;
        for (int i = 0; i < n; i++) {
            double diag = mat[i][i];
            for (int j = 0; j <= n; j++) {
                mat[i][j] /= diag;
            }
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = mat[k][i];
                    for (int j = 0; j <= n; j++) {
                        mat[k][j] -= factor * mat[i][j];
                    }
                }
            }
        }
        return new double[]{mat[0][3], mat[1][3], mat[2][3]};
    }
}
