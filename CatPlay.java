import java.util.Scanner;

public class CatPlay {

    public boolean isCatPlaying (boolean summer, int temperature){
        if (summer==true ){ return summer && temperature >= 25 && temperature <= 45;
        }else { return summer && temperature >= 25 && temperature<= 35;}
    }

    public static void main(String[] args) {
        CatPlay catPlay=new CatPlay();
        Scanner scanner= new Scanner(System.in);
        System.out.println("Is it summer? ");
        boolean isItSummer = scanner.nextBoolean();
        System.out.println("What's the temperature: ");
        int temperature = scanner.nextInt();

        boolean answer = catPlay.isCatPlaying(isItSummer, temperature);
	System.out.print(answer);
    }
}