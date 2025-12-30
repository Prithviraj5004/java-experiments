import java.util.Scanner;
public class Exp1{
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        int num;
        double num1, num2;
        while(true){


        System.out.println("----------Welcome To A Simple Calculator----------");
        System.out.println("Enter a number to perform the operation");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
            System.out.println("5.Exit");
        num = scanner.nextInt();
        
        
        if(num>=1 && num<=4) {


            System.out.println("Enter Your First NO:");
            num1 = scanner.nextDouble();

            System.out.println("Enter Your Second NO:");
            num2 = scanner.nextDouble();
            switch(num) {
                case 1:
                    System.out.println(num1 + num2);
                    break;
                case 2:
                    System.out.println(num1 - num2);
                    break;
                case 3:
                    System.out.println(num1 * num2);
                    break;
                case 4:
                    System.out.println(num1 / num2);
                    break;
            }
        }
        else if (num==5) {
            System.out.println("Thanks For Using Calculator.....");
            break;

            
        }
        else{
            System.out.println("Invalid Choice!!!!");
        }



        }
    }

}