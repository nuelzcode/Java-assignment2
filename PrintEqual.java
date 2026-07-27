import java.util.Scanner;

public class PrintEqual {
    public static void printEqual(int first, int second , int third){
        if(first == second && second == third){
            System.out.print("All numbers are equal");
        } else if (first != second && second != third && first!=third) {
            System.out.print("All numbers are different");
        } else if(first < 0 || second < 0 || third < 0 ){
        System.out.print("invalid input");  
        }else{
            System.out.print("Neither all are equal or different");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();
        System.out.print("Enter the third number: ");
        int num3 = scanner.nextInt();
        PrintEqual.printEqual(num1, num2, num3);
    }
}
