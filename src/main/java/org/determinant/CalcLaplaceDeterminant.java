package org.determinant;
// ریحانه شیری    شماره دانشجویی : 4042023016
public class CalcLaplaceDeterminant {
    /**
     * تابع بازگشتی برای محاسبه دترمینان ماتریس مربعی با بسط لاپلاس
     * در واقع همان روش بسط که در دبیرستان هم داشتیم
     */
    public static double calcDeterminant(double[][] matrix) {
        // یافتن تعداد سطر و ستون ماتریس n * n
        int n = matrix.length;
        // حالت پایه ۱: اگر ماتریس ۱ در ۱ باشد
        if (n == 1) {
            return matrix[0][0];
        }

        // حالت پایه ۲: اگر ماتریس ۲ در ۲ باشد (فرمول ad - bc)
        if (n == 2) {
            return (matrix[0][0] * matrix[1][1]) - (matrix[0][1] * matrix[1][0]);
        }

        double det = 0;

        // بسط لاپلاس روی سطر اول (سطح صفرم)
        for (int j = 0; j < n; j++) {
            // ساخت زیرماتریس (کوچک‌تر) با حذف سطر ۰( صفر ) و ستون j
            double[][] subMatrix = createSubMatrix(matrix, 0, j);

            // محاسبه علامت بر اساس (-1)^(i + j) -> اینجا سطر همیشه 0 است پس (-1)^j
            double sign = ((0 + j) % 2 == 0) ? 1.0 : -1.0;

            // رابطه بازگشتی: det += sign * matrix[0][j] * det(subMatrix)
            det += sign * matrix[0][j] * calcDeterminant(subMatrix);
        }

        return det;
    }

    /**
     * تابعی کمکی برای ساخت زیرماتریس (حذف سطر i و ستون j)
     */
    public static double[][] createSubMatrix(double[][] matrix, int excludingRow, int excludingCol) {
        int n = matrix.length;
        double[][] subMatrix = new double[n - 1][n - 1];

        int subRow = 0;
        for (int i = 0; i < n; i++) {
            // سطر انتخابی را رد می‌کنیم
            if (i == excludingRow) {
                continue;
            }

            int subCol = 0;
            for (int j = 0; j < n; j++) {
                // ستون انتخابی را رد می‌کنیم
                if (j == excludingCol) {
                    continue;
                }

                subMatrix[subRow][subCol] = matrix[i][j];
                subCol++;
            }
            subRow++;
        }

        return subMatrix;
    }

}
