package org.determinant;
import java.util.Scanner;
//  پروژه پیاده سازی دترمینان به روش بسط لاپلاس و بررسی پیچیدگی آن
// ریحانه شیری / شماره دانشجویی :4042023016
// نکته: بررسی پیچیدگی این پروژه در فایل README.md
// قرار می گیرد.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter matrix dimension (n): ");
        int n = scanner.nextInt();

        double[][] matrix = new double[n][n];
        System.out.println("Enter the elements of the " + n + "x" + n + " matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = scanner.nextDouble();
            }
        }

        double result = CalcLaplaceDeterminant.calcDeterminant(matrix);
        System.out.printf("Determinant = %.2f\n", result);

        scanner.close();
    }
        }