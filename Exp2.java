import java.util.Scanner;

public class Exp2 {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);


System.out.print("Enter the number of elements: ");
int size = scanner.nextInt();

int[] numbers = new int[size];

System.out.println("Enter " + size + " Elements:");
for (int i = 0; i < size; i++) {
numbers[i] = scanner.nextInt();
}

int oddNumCount = 0;
int evenNumCount = 0;

for (int num : numbers) {
if (num % 2 == 0) {
evenNumCount++;
} else {
oddNumCount++;
}
}

System.out.println("Even No. Count = " + evenNumCount);
System.out.println("Odd No. Count = " + oddNumCount);
}
}