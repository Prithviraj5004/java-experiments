import java.util.Scanner;

public class Exp3 {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

int[][] matrix1 = new int[2][2];
int[][] matrix2 = new int[2][2];
System.out.println("Enter elements for the first 2x2 matrix:");
for (int i = 0; i < 2; i++) {
for (int j = 0; j < 2; j++) {
System.out.print("Element at [" + i + "][" + j + "]: ");
matrix1[i][j] = scanner.nextInt();
}
}

System.out.println("\nEnter elements for the second 2x2 matrix:");
for (int i = 0; i < 2; i++) {
for (int j = 0; j < 2; j++) {
System.out.print("Element at [" + i + "][" + j + "]: ");
matrix2[i][j] = scanner.nextInt();
}
}
System.out.println("\nElement-wise multiplication result:");
for (int i = 0; i < 2; i++) {
for (int j = 0; j < 2; j++) {
int product = matrix1[i][j] * matrix2[i][j];
System.out.println("Product at [" + i + "][" + j + "] = " + product);
}
}
scanner.close();
}
}