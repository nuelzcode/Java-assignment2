import java.util.Scanner;

public class MinToYears {

    public void printYearsAndDays(long minutes){
        int years = (int)minutes/525600;
        int days = (int) (minutes%525600)/1440;
        if(minutes<0){
            System.out.print("invalid Value");
        }else{
            System.out.println(minutes+ " minutes = "+ years+ " years and " +days + " days.");
        }

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MinToYears printYears= new MinToYears();
        System.out.print("Input the time in minutes: ");
        printYears.printYearsAndDays(scanner.nextLong());

    }
}