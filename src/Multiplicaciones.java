@SuppressWarnings("DuplicatedCode")
public class Multiplicaciones
{
    public static void multiplicacionTradicional(int[][] multA, int[][] multB, int[][] prod, int n)
    {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    prod[i][j] = multA[i][k] * multB[k][j];
                }
            }
        }
    }

    public static void multiplicacionDR1(int[][] multA, int[][] multB, int[][] prod, int n)
    {
        if (n == 1) { // caso base
            prod[0][0] = multA[0][0] * multB[0][0];
            return;
        }

        int m = n / 2;

        int[][] A11 = new int[m][m];
        int[][] A12 = new int[m][m];
        int[][] A21 = new int[m][m];
        int[][] A22 = new int[m][m];

        int[][] B11 = new int[m][m];
        int[][] B12 = new int[m][m];
        int[][] B21 = new int[m][m];
        int[][] B22 = new int[m][m];

        for (int i = 0; i < m; i++)
            for (int j = 0; j < m; j++) {
                A11[i][j] = multA[i][j];
                A12[i][j] = multA[i][j + m];
                A21[i][j] = multA[i + m][j];
                A22[i][j] = multA[i + m][j + m];

                B11[i][j] = multB[i][j];
                B12[i][j] = multB[i][j + m];
                B21[i][j] = multB[i + m][j];
                B22[i][j] = multB[i + m][j + m];
            }

        int[][] C11 = new int[m][m];
        int[][] C12 = new int[m][m];
        int[][] C21 = new int[m][m];
        int[][] C22 = new int[m][m];

        int[][] temp = new int[m][m];

        // C11 = A11*B11 + A12*B21
        multiplicacionDR1(A11, B11, C11, m);
        multiplicacionDR1(A12, B21, temp, m);
        sumaMatriz(C11, temp, C11, m);

        // C12 = A11*B12 + A12*B22
        multiplicacionDR1(A11, B12, C12, m);
        multiplicacionDR1(A12, B22, temp, m);
        sumaMatriz(C12, temp, C12, m);

        // C21 = A21*B11 + A22*B21
        multiplicacionDR1(A21, B11, C21, m);
        multiplicacionDR1(A22, B21, temp, m);
        sumaMatriz(C21, temp, C21, m);

        // C22 = A21*B12 + A22*B22
        multiplicacionDR1(A21, B12, C22, m);
        multiplicacionDR1(A22, B22, temp, m);
        sumaMatriz(C22, temp, C22, m);

        for (int i = 0; i < m; i++)
            for (int j = 0; j < m; j++) {
                prod[i][j] = C11[i][j];
                prod[i][j + m] = C12[i][j];
                prod[i + m][j] = C21[i][j];
                prod[i + m][j + m] = C22[i][j];
            }
    }

    public static void multiplicacionDR2(int[][] multA, int[][] multB, int[][] prod, int n)
    {
        if (n == 1) {
            prod[0][0] = multA[0][0] * multB[0][0];
            return;
        }

        int m = n / 2;

        int[][] A11 = new int[m][m];
        int[][] A12 = new int[m][m];
        int[][] A21 = new int[m][m];
        int[][] A22 = new int[m][m];

        int[][] B11 = new int[m][m];
        int[][] B12 = new int[m][m];
        int[][] B21 = new int[m][m];
        int[][] B22 = new int[m][m];

        for (int i = 0; i < m; i++)
            for (int j = 0; j < m; j++) {
                A11[i][j] = multA[i][j];
                A12[i][j] = multA[i][j + m];
                A21[i][j] = multA[i + m][j];
                A22[i][j] = multA[i + m][j + m];

                B11[i][j] = multB[i][j];
                B12[i][j] = multB[i][j + m];
                B21[i][j] = multB[i + m][j];
                B22[i][j] = multB[i + m][j + m];
            }

        int[][] P1 = new int[m][m];
        int[][] P2 = new int[m][m];
        int[][] P3 = new int[m][m];
        int[][] P4 = new int[m][m];
        int[][] P5 = new int[m][m];
        int[][] P6 = new int[m][m];
        int[][] P7 = new int[m][m];

        int[][] temp1 = new int[m][m];
        int[][] temp2 = new int[m][m];

        int[][] C11 = new int[m][m];
        int[][] C12 = new int[m][m];
        int[][] C21 = new int[m][m];
        int[][] C22 = new int[m][m];

        // P1 = (A11 + A22) * (B11 + B22)
        sumaMatriz(A11, A22, temp1, m);
        sumaMatriz(B11, B22, temp2, m);
        multiplicacionDR2(temp1, temp2, P1, m);

        // P2 = (A21 + A22) * B11
        sumaMatriz(A21, A22, temp1, m);
        multiplicacionDR2(temp1, B11, P2, m);

        // P3 = A11 * (B12 - B22)
        restaMatriz(B12, B22, temp1, m);
        multiplicacionDR2(A11, temp1, P3, m);

        // P4 = A22 * (B21 - B11)
        restaMatriz(B21, B11, temp1, m);
        multiplicacionDR2(A22, temp1, P4, m);

        // P5 = (A11 + A12) * B22
        sumaMatriz(A11, A12, temp1, m);
        multiplicacionDR2(temp1, B22, P5, m);

        // P6 = (A21 - A11) * (B11 + B12)
        restaMatriz(A21, A11, temp1, m);
        sumaMatriz(B11, B12, temp2, m);
        multiplicacionDR2(temp1, temp2, P6, m);

        // P7 = (A12 - A22) * (B21 + B22)
        restaMatriz(A12, A22, temp1, m);
        sumaMatriz(B21, B22, temp2, m);
        multiplicacionDR2(temp1, temp2, P7, m);

        // C11 = P1 + P4 - P5 + P7
        sumaMatriz(P1, P4, temp1, m);
        restaMatriz(temp1, P5, temp2, m);
        sumaMatriz(temp2, P7, C11, m);

        // C12 = P3 + P5
        sumaMatriz(P3, P5, C12, m);

        // C21 = P2 + P4
        sumaMatriz(P2, P4, C21, m);

        // C22 = P1 + P3 - P2 + P6
        sumaMatriz(P1, P3, temp1, m);
        restaMatriz(temp1, P2, temp2, m);
        sumaMatriz(temp2, P6, C22, m);

        for (int i = 0; i < m; i++)
            for (int j = 0; j < m; j++) {
                prod[i][j] = C11[i][j];
                prod[i][j + m] = C12[i][j];
                prod[i + m][j] = C21[i][j];
                prod[i + m][j + m] = C22[i][j];
            }
    }

    private static void sumaMatriz(int[][] sumaA, int[][] sumaB, int[][] res, int n) {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                res[i][j] = sumaA[i][j] + sumaB[i][j];
    }

    private static void restaMatriz(int[][] restaA, int[][] restaB, int[][] res, int n) {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                res[i][j] = restaA[i][j] - restaB[i][j];
    }
}
